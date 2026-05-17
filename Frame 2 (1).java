import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class Frame extends JFrame implements ActionListener, MouseListener {

    JLabel title, nameLbl, ageLbl, phoneLbl, genderLbl, bloodLbl;

    JTextField nameField, ageField, phoneField;

    JRadioButton male, female;

    ButtonGroup genderGroup;

    JComboBox<String> bloodGroup;

    JButton saveBtn, delBtn, showBtn;

    JTextArea output;

    JScrollPane sp;

    Color bgColor = new Color(0, 84, 97);

    Font titleFont = new Font("Consolas", Font.BOLD, 22);

    String[] groups = {"A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-"};

    public Frame() {

        setTitle("Blood Bank");
        setSize(800, 500);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        getContentPane().setBackground(bgColor);

        title = new JLabel("Donate Blood Save Lives");
        title.setBounds(230, 20, 400, 30);
        title.setFont(titleFont);
        title.setForeground(Color.WHITE);
        add(title);

        nameLbl = new JLabel("Name:");
        nameLbl.setBounds(100, 80, 100, 25);
        nameLbl.setForeground(Color.WHITE);
        add(nameLbl);

        ageLbl = new JLabel("Age:");
        ageLbl.setBounds(100, 120, 100, 25);
        ageLbl.setForeground(Color.WHITE);
        add(ageLbl);

        phoneLbl = new JLabel("Phone:");
        phoneLbl.setBounds(100, 160, 100, 25);
        phoneLbl.setForeground(Color.WHITE);
        add(phoneLbl);

        genderLbl = new JLabel("Gender:");
        genderLbl.setBounds(100, 200, 100, 25);
        genderLbl.setForeground(Color.WHITE);
        add(genderLbl);

        bloodLbl = new JLabel("Blood Group:");
        bloodLbl.setBounds(100, 240, 100, 25);
        bloodLbl.setForeground(Color.WHITE);
        add(bloodLbl);

        nameField = new JTextField();
        nameField.setBounds(220, 80, 150, 25);
        add(nameField);

        ageField = new JTextField();
        ageField.setBounds(220, 120, 150, 25);
        add(ageField);

        phoneField = new JTextField();
        phoneField.setBounds(220, 160, 150, 25);
        add(phoneField);

        male = new JRadioButton("Male");
        female = new JRadioButton("Female");

        male.setBounds(220, 200, 70, 25);
        female.setBounds(300, 200, 80, 25);

        male.setBackground(bgColor);
        female.setBackground(bgColor);

        male.setForeground(Color.WHITE);
        female.setForeground(Color.WHITE);

        genderGroup = new ButtonGroup();

        genderGroup.add(male);
        genderGroup.add(female);

        add(male);
        add(female);

        bloodGroup = new JComboBox<>(groups);
        bloodGroup.setBounds(220, 240, 150, 25);
        add(bloodGroup);

        saveBtn = new JButton("Save");
        saveBtn.setBounds(100, 300, 90, 30);
        saveBtn.addActionListener(this);
        saveBtn.addMouseListener(this);
        add(saveBtn);

        delBtn = new JButton("Delete");
        delBtn.setBounds(210, 300, 90, 30);
        delBtn.addActionListener(this);
        delBtn.addMouseListener(this);
        add(delBtn);

        showBtn = new JButton("Show File Data");
        showBtn.setBounds(320, 300, 150, 30);
        showBtn.addActionListener(this);
        showBtn.addMouseListener(this);
        add(showBtn);

        output = new JTextArea();
        output.setEditable(false);

        sp = new JScrollPane(output);
        sp.setBounds(450, 80, 300, 300);

        add(sp);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == saveBtn) {

            try {

                String name = nameField.getText();
                String ageText = ageField.getText();
                String phone = phoneField.getText();

                if (name.replaceAll(" ", "").isEmpty()
                        || ageText.replaceAll(" ", "").isEmpty()
                        || phone.replaceAll(" ", "").isEmpty()) {

                    throw new Exception("All fields are required");
                }

                int age = Integer.parseInt(ageText);

                if (!male.isSelected() && !female.isSelected()) {

                    throw new Exception("Select gender");
                }

                String gender = male.isSelected() ? "Male" : "Female";

                String blood = bloodGroup.getSelectedItem().toString();

                output.append(
                        "Name: " + name +
                        "\nAge: " + age +
                        "\nPhone: " + phone +
                        "\nGender: " + gender +
                        "\nBlood Group: " + blood +
                        "\n----------------------\n"
                );

                FileWriter fw = new FileWriter("blood.txt", true);

                fw.write(
                        "Name: " + name +
                        "\nAge: " + age +
                        "\nPhone: " + phone +
                        "\nGender: " + gender +
                        "\nBlood Group: " + blood +
                        "\n----------------------\n"
                );

                fw.close();

                JOptionPane.showMessageDialog(this, "Data Saved Successfully");

            }

            catch (NumberFormatException e) {

                JOptionPane.showMessageDialog(this, "Age must be a number");
            }

            catch (Exception e) {

                JOptionPane.showMessageDialog(this, e.getMessage());
            }
        }

        if (ae.getSource() == delBtn) {

            nameField.setText("");
            ageField.setText("");
            phoneField.setText("");

            genderGroup.clearSelection();

            bloodGroup.setSelectedIndex(0);

            output.setText("");
        }

        if (ae.getSource() == showBtn) {

            try {

                output.setText("");

                BufferedReader br = new BufferedReader(new FileReader("blood.txt"));

                String line;

                while ((line = br.readLine()) != null) {

                    output.append(line + "\n");
                }

                br.close();
            }

            catch (Exception e) {

                JOptionPane.showMessageDialog(this, "File not found");
            }
        }
    }

    public void mouseClicked(MouseEvent e) {

    }

    public void mousePressed(MouseEvent e) {

    }

    public void mouseReleased(MouseEvent e) {

    }

    public void mouseEntered(MouseEvent e) {

    }

    public void mouseExited(MouseEvent e) {

    }

    public static void main(String[] args) {

        new Frame();
    }
}
