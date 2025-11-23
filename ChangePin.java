package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ChangePin extends JFrame implements ActionListener {
    JPasswordField p1,p2;
    JButton b1,b2;
    String pin;
    ChangePin(String pin) {
        this.pin=pin;
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icon/atm2.png"));
        Image i2=i1.getImage().getScaledInstance(1550,830,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel lImage = new JLabel(i3);
        lImage.setBounds(0,0,1550,830);
        add(lImage);

        JLabel l1=new JLabel("CHANGE YOUR PIN");
        l1.setForeground(Color.WHITE);
        l1.setFont(new Font("System", Font.BOLD, 16));
        l1.setBounds(430,180,400,35);
        lImage.add(l1);

        JLabel l2=new JLabel("NEW PIN");
        l2.setForeground(Color.WHITE);
        l2.setFont(new Font("System", Font.BOLD, 16));
        l2.setBounds(430,220,400,35);
        lImage.add(l2);

        p1=new JPasswordField();
        p1.setBackground(new Color(65,125,128));
        p1.setForeground(Color.WHITE);
        p1.setBounds(430,260,200,35);
        p1.setFont(new Font("Raleway", Font.BOLD, 22));
        lImage.add(p1);

        JLabel l3=new JLabel("REENTER NEW PIN :");
        l3.setForeground(Color.WHITE);
        l3.setFont(new Font("System", Font.BOLD, 16));
        l3.setBounds(430,300,400,35);
        lImage.add(l3);

        p2=new JPasswordField();
        p2.setBackground(new Color(65,125,128));
        p2.setForeground(Color.WHITE);
        p2.setBounds(430,340,200,35);
        p2.setFont(new Font("Raleway", Font.BOLD, 22));
        lImage.add(p2);

        b1=new JButton("CHANGE");
        b1.setBounds(700,362,150,35);
        b1.setBackground(new Color(65,125,128));
        b1.setForeground(Color.WHITE);
        b1.addActionListener(this);
        lImage.add(b1);

        //Cancel button
        //Deposit button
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
        try {
            String pin1 = new String(p1.getPassword());
            String pin2 = new String(p2.getPassword());

            if(pin1.equals("")) {
                JOptionPane.showMessageDialog(null,"ENTER NEW PIN");
                return;
            }
            if(pin2.equals("")) {
                JOptionPane.showMessageDialog(null,"RE-ENTER NEW PIN");
                return;
            }
            if(!pin1.equals(pin2)) {
                JOptionPane.showMessageDialog(null,"PIN INVALID");
                return;
            }

            if(e.getSource() == b1) {
                Con c = new Con();
                String q1 = "update bank set pin='" + pin1 + "' where pin='" + pin + "'";
                String q2 = "update login set pin='" + pin1 + "' where pin='" + pin + "'";
                String q3 = "update signupthree set pin='" + pin1 + "' where pin='" + pin + "'";

                int res1 = c.statement.executeUpdate(q1);
                int res2 = c.statement.executeUpdate(q2);
                int res3 = c.statement.executeUpdate(q3);

                if(res1 > 0 || res2 > 0 || res3 > 0) {
                    JOptionPane.showMessageDialog(null,"PIN CHANGED SUCCESSFULLY");
                    setVisible(false);
                    new Main_Class(pin1);
                } else {
                    JOptionPane.showMessageDialog(null,"Old PIN not found in database");
                }
            } else if(e.getSource() == b2) {
                setVisible(false);
                new Main_Class(pin);
            }
        } catch(Exception ex) {
            ex.printStackTrace();
        }
    }


    public static void main(String[] args) {
        new ChangePin("");

    }
}
