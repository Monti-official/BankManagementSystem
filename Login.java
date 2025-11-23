package bank.management.system;

import com.sun.tools.javac.Main;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Login extends JFrame implements ActionListener {

    JLabel label1, label2,label3;
    JTextField text2;
    JButton button1,button2,button3;
    JPasswordField password3;
    Login()
    {
        super("Bank Management System");

        ImageIcon i1= new ImageIcon(ClassLoader.getSystemResource("icon/bank.png"));
        Image i2= i1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        ImageIcon i3= new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(350,10,100,100);
        add(image);


        ImageIcon card= new ImageIcon(ClassLoader.getSystemResource("icon/card.png"));
        Image card1= card.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        ImageIcon card2= new ImageIcon(card1);
        JLabel card3 = new JLabel(card2);
        card3.setBounds(630,350,100,100);
        add(card3);


        label1 = new JLabel("WELCOME TO ATM");
        label1.setForeground(Color.WHITE);
        label1.setFont(new Font("AvantGrade", Font.BOLD, 38));
        label1.setBounds(230,125,450,40);
        add(label1);

        label2 = new JLabel("Card No:");
        label2.setFont(new Font("Raleway", Font.BOLD, 28));
        label2.setForeground(Color.WHITE);
        label2.setBounds(150,190,375,30);
        add(label2);

        text2 = new JTextField(15);
        text2.setBounds(325,190,230,30);
        text2.setFont(new Font("Arial", Font.BOLD, 14));
        add(text2);

        label3 = new JLabel("PIN: ");
        label3.setFont(new Font("Railways", Font.BOLD, 28));
        label3.setForeground(Color.WHITE);
        label3.setBounds(150,250,375,30);
        add(label3);
        password3 = new JPasswordField(15);
        password3.setBounds(325,250,230,30);
        password3.setFont(new Font("Arial", Font.BOLD, 14));
        add(password3);

        button1 = new JButton("SIGN IN");

        button1.setFont(new Font("Arial", Font.BOLD, 14));
        button1.setForeground(Color.WHITE);
        button1.setBackground(Color.BLACK);
        button1.setBounds(300,300,100,30);
        button1.addActionListener(this);
        add(button1);


        button2 = new JButton("CLEAR");
        button2.setFont(new Font("Arial", Font.BOLD, 14));
        button2.setForeground(Color.WHITE);
        button2.setBackground(Color.BLACK);
        button2.setBounds(430,300,100,30);
        button2.addActionListener(this);
        add(button2);


        button3 = new JButton("SIGN UP");
        button3.setFont(new Font("Arial", Font.BOLD, 14));
        button3.setForeground(Color.WHITE);
        button3.setBackground(Color.BLACK);
        button3.setBounds(300,350,230,30);
        button3.addActionListener(this);
        add(button3);






        ImageIcon bg= new ImageIcon(ClassLoader.getSystemResource("icon/backbg.png"));
        Image bg1= bg.getImage().getScaledInstance(850, 480, Image.SCALE_DEFAULT);
        ImageIcon bg2= new ImageIcon(bg1);
        JLabel bg3 = new JLabel(bg2);
        bg3.setBounds(0,0,850,480);
        add(bg3);


        setLayout(null);

        setSize(850,480);
        setUndecorated(true);
        setLocation(450,200);


        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try
        {
            if(e.getSource()==button1)
            {
                Con c= new Con();
                String cardNo = text2.getText();
                String pin = password3.getText();
                String q="select * from login where Card_no='"+cardNo+"' and pin='"+pin+"'";
                ResultSet resultSet = c.statement.executeQuery(q);
                if(resultSet.next())
                {
                    setVisible(false);
                    new Main_Class(pin);
                }
                else {
                    JOptionPane.showMessageDialog(null,"Invalid Card Number or PIN");
                }
            }
            else if(e.getSource()==button2)
            {
                text2.setText("");
                password3.setText("");
            }
            else if(e.getSource()==button3)
            {
                new Signup();
                setVisible(false);

            }
        }catch (Exception E)
        {
            E.printStackTrace();
        }

    }

    public static void main(String[] args) {
        new Login();
    }
}
