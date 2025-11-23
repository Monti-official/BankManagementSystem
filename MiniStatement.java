package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;

public class MiniStatement extends JFrame implements ActionListener {
    String pin;
    JButton button;
    JTextArea statementArea;

    MiniStatement(String pin) {
        this.pin = pin;

        setTitle("Mini Statement");
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        setSize(400, 600);
        setLocation(20, 20);

        // Bank Name
        JLabel l2 = new JLabel("BISWAS BANK", SwingConstants.CENTER);
        l2.setFont(new Font("System", Font.BOLD, 20));
        l2.setBounds(100, 20, 200, 30);
        add(l2);

        // Card Number
        JLabel l3 = new JLabel();
        l3.setFont(new Font("System", Font.PLAIN, 14));
        l3.setBounds(20, 70, 350, 20);
        add(l3);

        // Transactions area
        statementArea = new JTextArea();
        statementArea.setEditable(false);
        statementArea.setFont(new Font("System", Font.PLAIN, 13));

        JScrollPane scrollPane = new JScrollPane(statementArea);
        scrollPane.setBounds(20, 110, 350, 350);
        add(scrollPane);

        // Balance
        JLabel l4 = new JLabel();
        l4.setFont(new Font("System", Font.BOLD, 14));
        l4.setBounds(20, 480, 350, 20);
        add(l4);

        // Fetch Card Number
        try {
            Con c = new Con();
            ResultSet rs = c.statement.executeQuery("select * from login where pin ='" + pin + "'");
            while (rs.next()) {
                String cardNo = rs.getString("card_no");
                l3.setText("Card Number: " + cardNo.substring(0, 4) + "-XXXX-XXXX-" + cardNo.substring(12));
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        // Fetch Transactions
        try {
            Con c = new Con();
            ResultSet rs = c.statement.executeQuery("select * from Bank where pin='" + pin + "'");
            int balance = 0;
            StringBuilder sb = new StringBuilder();

            while (rs.next()) {
                sb.append(rs.getString("date"))
                        .append("    ")
                        .append(rs.getString("type"))
                        .append("    Rs. ")
                        .append(rs.getString("amount"))
                        .append("\n");

                if (rs.getString("type").equals("Deposit")) {
                    balance += Integer.parseInt(rs.getString("amount"));
                } else {
                    balance -= Integer.parseInt(rs.getString("amount"));
                }
            }

            statementArea.setText(sb.toString());
            l4.setText("Your Total Balance is Rs. " + balance);
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        // Exit Button
        button = new JButton("EXIT");
        button.setBounds(150, 520, 100, 30);
        button.setBackground(Color.black);
        button.setForeground(Color.white);
        button.addActionListener(this);
        add(button);
        setUndecorated(true);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        setVisible(false);
    }

    public static void main(String[] args) {
        new MiniStatement("1234"); // test with PIN
    }
}
