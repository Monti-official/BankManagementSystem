package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.ConnectException;
import java.sql.Connection;
import java.util.Date;

public class Deposit extends JFrame implements ActionListener {
    TextField textfield;
    JButton b1,b2;
    String pin;
    Deposit(String pin)
    {
        this.pin=pin;
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icon/atm2.png"));
        Image i2=i1.getImage().getScaledInstance(1550,830,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel lImage = new JLabel(i3);
        lImage.setBounds(0,0,1550,830);
        add(lImage);

        JLabel l1=new JLabel("ENTER AMOUNT YOU WANT TO DEPOSIT");
        l1.setForeground(Color.WHITE);
        l1.setFont(new Font("System", Font.BOLD, 16));
        l1.setBounds(460,180,400,35);
        lImage.add(l1);

        textfield=new TextField();
        textfield.setBackground(new Color(65,125,128));
        textfield.setForeground(Color.WHITE);
        textfield.setBounds(460,230,320,25);
        textfield.setFont(new Font("Raleway", Font.BOLD, 22));
        lImage.add(textfield);
        //Deposit button
        b1=new JButton("DEPOSIT");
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
        try
        {
            String amount=textfield.getText();
            Date date = new Date();
            if(e.getSource()==b1)
            {
                if(textfield.getText().equals(""))
                    JOptionPane.showMessageDialog(null, "Enter Amount to Deposit");
                else {
                    Con c=new Con();
                    c.statement.executeUpdate("insert into bank values('"+pin+"','"+date+"','Deposit','"+amount+"')");
                    JOptionPane.showMessageDialog(null, "Rs. "+amount+"/- Deposited Successfully");
                    setVisible(false);
                    new Main_Class(pin);
                }
            }
            else if(e.getSource()==b2)
            {
                new Main_Class(pin);
                setVisible(false);

            }
        }catch(Exception ex)
        {
            ex.printStackTrace();
        }

    }

    public static void main(String[] args) {
        new Deposit("");
    }
}
