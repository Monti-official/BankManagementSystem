package bank.management.system;

import com.sun.tools.javac.Main;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

public class Withdrawal extends JFrame implements ActionListener {
    TextField textfield;
    JButton b1,b2;
    String pin;
    Withdrawal(String pin) {
        this.pin=pin;
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icon/atm2.png"));
        Image i2=i1.getImage().getScaledInstance(1550,830,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel lImage = new JLabel(i3);
        lImage.setBounds(0,0,1550,830);
        add(lImage);

        JLabel l1=new JLabel("MAXIMUM WITHDRAWAL IS RS. 10,000 /-");
        l1.setForeground(Color.WHITE);
        l1.setFont(new Font("System", Font.BOLD, 16));
        l1.setBounds(460,180,700,35);
        lImage.add(l1);

        JLabel l2=new JLabel("PLEASE ENTER YOUR AMOUNT ");
        l2.setForeground(Color.WHITE);
        l2.setFont(new Font("System", Font.BOLD, 16));
        l2.setBounds(460,220,400,35);
        lImage.add(l2);

        textfield=new TextField();
        textfield.setBackground(new Color(65,125,128));
        textfield.setForeground(Color.WHITE);
        textfield.setBounds(460,260,320,25);
        textfield.setFont(new Font("Raleway", Font.BOLD, 22));
        lImage.add(textfield);
        //Deposit button
        b1=new JButton("WITHDRAW");
        b1.setBounds(700,362,150,35);
        b1.setBackground(new Color(65,125,128));
        b1.setForeground(Color.WHITE);
        b1.addActionListener(this);
        lImage.add(b1);

        //Cancel button
        b2=new JButton("BACK");
        b2.setBounds(700,406,150,35);
        b2.setBackground(new Color(65,125,128));
        b2.setForeground(Color.WHITE);
        b2.addActionListener(this);
        lImage.add(b2);


        setLayout(null);
        setSize(1550,1080);
        setUndecorated(true);
        setLocation(0,0);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == b1) {
            try {
                String amountText = textfield.getText().trim();
                if (amountText.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Please enter the amount you want to withdraw");
                    return;
                }

                int amount;
                try {
                    amount = Integer.parseInt(amountText);
                } catch (NumberFormatException nfe) {
                    JOptionPane.showMessageDialog(null, "Please enter a valid number");
                    return;
                }

                if (amount <= 0 || amount > 10000) {
                    JOptionPane.showMessageDialog(null, "Amount must be between 1 and 10000");
                    return;
                }

                Con c = new Con();
                ResultSet resultSet = c.statement.executeQuery("SELECT * FROM bank WHERE pin='" + pin + "'");
                int balance = 0;
                boolean hasTransactions = false;

                while (resultSet.next()) {
                    hasTransactions = true;
                    if (resultSet.getString("type").equals("Deposit")) {
                        balance += Integer.parseInt(resultSet.getString("amount"));
                    } else {
                        balance -= Integer.parseInt(resultSet.getString("amount"));
                    }
                }

                if (!hasTransactions) {
                    JOptionPane.showMessageDialog(null, "No account found with this PIN");
                    return;
                }

                if (balance < amount) {
                    JOptionPane.showMessageDialog(null, "Insufficient balance");
                    return;
                }

                java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                String date = sdf.format(new java.util.Date());

                c.statement.executeUpdate("INSERT INTO bank VALUES('" + pin + "','" + date + "','Withdrawal','" + amount + "')");

                JOptionPane.showMessageDialog(null, "Rs. " + amount + "/- successfully withdrawn");
                setVisible(false);
                new Main_Class(pin);

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
                ex.printStackTrace();
            }
        } else if (e.getSource() == b2) {
            setVisible(false);
            new Main_Class(pin);
        }
    }


    public static void main(String[] args) {
        new Withdrawal("");
    }

}
