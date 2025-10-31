import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class RegistrationForm extends JFrame implements ActionListener {


    private JTextField nameField;
    private JTextField mobileField;
    private JRadioButton male;
    private JRadioButton female;
    private ButtonGroup genderGroup;
    private JComboBox<String> dateCombo;  // Added <String> generic type
    private JComboBox<String> monthCombo; // Added <String> generic type
    private JComboBox<String> yearCombo;  // Added <String> generic type
    private JTextArea addressArea;
    private JCheckBox checkBox;
    private JButton submitButton;
    private JButton resetButton;
    private JTextArea outputArea;
    private Container pane;
    private JLabel success;

    public RegistrationForm() {
        setTitle("Registration Form");
        setSize(750, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        pane = getContentPane();
        pane.setBackground(Color.GRAY);
        pane.setLayout(null);


        JLabel title = new JLabel("Registration Form");
        title.setFont(new Font("Arial", Font.PLAIN, 30));
        title.setForeground(Color.black);
        title.setSize(300, 40);
        title.setLocation(225, 10);
        pane.add(title);

        JLabel name = new JLabel("Name");
        name.setFont(new Font("Arial", Font.PLAIN, 15));
        name.setForeground(Color.black);
        name.setSize(70, 25);
        name.setLocation(25, 80);
        pane.add(name);

        nameField = new JTextField();
        nameField.setSize(200, 20);
        nameField.setLocation(115, 80);
        pane.add(nameField);


        JLabel mobile = new JLabel("Mobile");
        mobile.setFont(new Font("Arial", Font.PLAIN, 15));
        mobile.setForeground(Color.black);
        mobile.setSize(70, 25);
        mobile.setLocation(25, 120);
        pane.add(mobile);

        mobileField = new JTextField();
        mobileField.setSize(200, 20);
        mobileField.setLocation(115, 120);
        pane.add(mobileField);


        JLabel gender = new JLabel("Gender");
        gender.setFont(new Font("Arial", Font.PLAIN, 15));
        gender.setForeground(Color.black);
        gender.setSize(70, 25);
        gender.setLocation(25, 160);
        pane.add(gender);

        male = new JRadioButton("Male");
        male.setFont(new Font("Arial", Font.PLAIN, 15));
        male.setSize(70, 25);
        male.setLocation(115, 160);
        male.setBackground(Color.GRAY);
        pane.add(male);

        female = new JRadioButton("Female");
        female.setFont(new Font("Arial", Font.PLAIN, 15));
        female.setSize(100, 25);
        female.setLocation(200, 160);
        female.setBackground(Color.GRAY);
        pane.add(female);

        genderGroup = new ButtonGroup();
        genderGroup.add(male);
        genderGroup.add(female);

        JLabel dob = new JLabel("DOB");
        dob.setFont(new Font("Arial", Font.PLAIN, 15));
        dob.setForeground(Color.black);
        dob.setSize(70, 25);
        dob.setLocation(25, 200);
        pane.add(dob);


        String[] date = {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31"};
        dateCombo = new JComboBox<>(date);
        dateCombo.setSize(50, 20);
        dateCombo.setLocation(115, 200);
        pane.add(dateCombo);

        String[] month = {"January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"};
        monthCombo = new JComboBox<>(month);
        monthCombo.setSize(100, 20);
        monthCombo.setLocation(170, 200);
        pane.add(monthCombo);

        String[] year = {"1995", "1996", "1997", "1998", "1999", "2000", "2001", "2002", "2003", "2004", "2005", "2006", "2007", "2008", "2009", "2010", "2011", "2012", "2013", "2014", "2015", "2016", "2017", "2018", "2019", "2020", "2021", "2022", "2023", "2024", "2025"};
        yearCombo = new JComboBox<>(year);
        yearCombo.setSize(70, 20);
        yearCombo.setLocation(275, 200);
        pane.add(yearCombo);

        JLabel address = new JLabel("Address");
        address.setFont(new Font("Arial", Font.PLAIN, 15));
        address.setForeground(Color.black);
        address.setSize(70, 25);
        address.setLocation(25, 240);
        pane.add(address);

        addressArea = new JTextArea();
        addressArea.setSize(200, 100);
        addressArea.setLocation(115, 240);
        addressArea.setLineWrap(true);
        pane.add(addressArea);

        checkBox = new JCheckBox("Accept Terms And Conditions");
        checkBox.setFont(new Font("Arial", Font.PLAIN, 15));
        checkBox.setSize(250, 20);
        checkBox.setLocation(60, 350);
        checkBox.setBackground(Color.GRAY);
        pane.add(checkBox);

        submitButton = new JButton("Submit");
        submitButton.setFont(new Font("Arial", Font.BOLD, 15));
        submitButton.setSize(100, 20);
        submitButton.setLocation(70, 380);
        submitButton.addActionListener(this);
        pane.add(submitButton);

        resetButton = new JButton("Reset");
        resetButton.setFont(new Font("Arial", Font.BOLD, 15));
        resetButton.setSize(100, 20);
        resetButton.setLocation(210, 380);
        resetButton.addActionListener(this);
        pane.add(resetButton);

        outputArea = new JTextArea();
        outputArea.setSize(300, 350);
        outputArea.setLocation(375, 80);
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        outputArea.setEditable(false);
        pane.add(outputArea);

        success=new JLabel("Registration Successful...");
        success.setSize(300,25);
        success.setForeground(Color.black);
        success.setFont(new Font("Arial",Font.BOLD,20));
        success.setLocation(65,410);
        success.setVisible(false);
        pane.add(success);
    }




    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == submitButton) {

            if (checkBox.isSelected()) {

                String name = nameField.getText();
                String mobile = mobileField.getText();

                String gender = "";
                if (male.isSelected()) {
                    gender = "Male";
                } else if (female.isSelected()) {
                    gender = "Female";
                }

                String dob = dateCombo.getSelectedItem() + "-" + monthCombo.getSelectedItem() + "-" + yearCombo.getSelectedItem();

                String address = addressArea.getText();

                String output = "Name: " + name + "\n";
                output += "Mobile: " + mobile + "\n";
                output += "Gender: " + gender + "\n";
                output += "DOB: " + dob + "\n";
                output += "Address: " + address + "\n";

                outputArea.setText(output);
                success.setVisible(true);


            } else {
                outputArea.setText("Please accept the Terms and\nConditions.");
                success.setVisible(false);
            }

        } else if (e.getSource() == resetButton) {
            nameField.setText("");
            mobileField.setText("");
            addressArea.setText("");
            outputArea.setText("");
            checkBox.setSelected(false);
            genderGroup.clearSelection();
            dateCombo.setSelectedIndex(0);
            monthCombo.setSelectedIndex(0);
            yearCombo.setSelectedIndex(0);
            success.setVisible(false);

        }
    }
}