package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class Signup3 extends JFrame implements ActionListener {
    String formNo;
    JCheckBox c1, c2, c3, c4,c5,c6;
    JButton s,c;
    JRadioButton r1,r2,r3,r4;
    Signup3( String formno) {
        super("APPLICATION FORM");
        this.formNo=formno;

        ImageIcon i1= new ImageIcon(ClassLoader.getSystemResource("icon/bank.png"));
        Image i2= i1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        ImageIcon i3= new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(150,5,100,100);
        add(image);

        JLabel l1=new JLabel("Page 3 :-");
        l1.setFont(new Font("Raleway",Font.BOLD,22));
        l1.setBounds(280,40,400,40);
        add(l1);

        JLabel l2=new JLabel("Account Details ");
        l2.setFont(new Font("Raleway",Font.BOLD,22));
        l2.setBounds(280,70,400,40);
        add(l2);
        //Account type
        JLabel lAcType=new JLabel("Account Type : ");
        lAcType.setFont(new Font("Raleway",Font.BOLD,18));
        lAcType.setBounds(100,140,200,30);
        add(lAcType);

        r1=new JRadioButton("Saving Account");
        r1.setFont(new Font("Raleway",Font.BOLD,16));
        r1.setBackground(new Color(215,252,252));
        r1.setBounds(100,180,150,30);
        add(r1);

        r2=new JRadioButton("Fixed Deposit Account");
        r2.setFont(new Font("Raleway",Font.BOLD,16));
        r2.setBackground(new Color(215,252,252));
        r2.setBounds(350,180,300,30);
        add(r2);

        r3=new JRadioButton("Current Account");
        r3.setFont(new Font("Raleway",Font.BOLD,16));
        r3.setBackground(new Color(215,252,252));
        r3.setBounds(100,220,250,30);
        add(r3);

        r4=new JRadioButton("Recurring Deposit Account");
        r4.setFont(new Font("Raleway",Font.BOLD,16));
        r4.setBackground(new Color(215,252,252));
        r4.setBounds(350,220,350,30);
        add(r4);

        ButtonGroup bg=new ButtonGroup();
        bg.add(r1);
        bg.add(r2);
        bg.add(r3);
        bg.add(r4);

        //Card No.
        JLabel lCard=new JLabel("Card Number : ");
        lCard.setFont(new Font("Raleway",Font.BOLD,18));
        lCard.setBounds(100,300,400,30);
        add(lCard);

        //16 digit card no.
        JLabel l16Card=new JLabel("(Your 16-Digit Card Number) ");
        l16Card.setFont(new Font("Raleway",Font.BOLD,12));
        l16Card.setBounds(100,330,400,30);
        add(l16Card);

        JLabel lCardNo=new JLabel("XXXX-XXXX-XXXX-4841");
        lCardNo.setFont(new Font("Raleway",Font.BOLD,18));
        lCardNo.setBounds(330,300,400,30);
        add(lCardNo);

        JLabel l16CardNo=new JLabel("(It would appear on atm card/cheque Book and Statements) ");
        l16CardNo.setFont(new Font("Raleway",Font.BOLD,12));
        l16CardNo.setBounds(330,330,500,30);
        add(l16CardNo);

        //PIN
        JLabel lPin=new JLabel("PIN : ");
        lPin.setFont(new Font("Raleway",Font.BOLD,18));
        lPin.setBounds(100,370,500,30);
        add(lPin);

        JLabel lPinNo=new JLabel("XXXX");
        lPinNo.setFont(new Font("Raleway",Font.BOLD,18));
        lPinNo.setBounds(330,370,200,30);
        add(lPinNo);

        JLabel lPass=new JLabel("(4-digit Password)");
        lPass.setFont(new Font("Raleway",Font.BOLD,12));
        lPass.setBounds(100,400,200,30);
        add(lPass);
        //Service Required
        JLabel lServ=new JLabel("Services Required");
        lServ.setFont(new Font("Raleway",Font.BOLD,18));
        lServ.setBounds(100,450,200,30);
        add(lServ);
        c1 = new JCheckBox("ATM CARD");
        c1.setBackground(new Color(215,252,252));
        c1.setFont(new Font("Raleway",Font.BOLD,16));
        c1.setBounds(100,500,200,30);
        add(c1);

        c2 = new JCheckBox("Internet Banking");
        c2.setBackground(new Color(215,252,252));
        c2.setFont(new Font("Raleway",Font.BOLD,16));
        c2.setBounds(350,500,200,30);
        add(c2);

        c3 = new JCheckBox("Mobile Banking");
        c3.setBackground(new Color(215,252,252));
        c3.setFont(new Font("Raleway",Font.BOLD,16));
        c3.setBounds(100,540,200,30);
        add(c3);

        c4 = new JCheckBox("EMAIL Alerts");
        c4.setBackground(new Color(215,252,252));
        c4.setFont(new Font("Raleway",Font.BOLD,16));
        c4.setBounds(350,540,200,30);
        add(c4);

        c5 = new JCheckBox("Cheque Book");
        c5.setBackground(new Color(215,252,252));
        c5.setFont(new Font("Raleway",Font.BOLD,16));
        c5.setBounds(100,580,200,30);
        add(c5);

        c6 = new JCheckBox("E-Statement");
        c6.setBackground(new Color(215,252,252));
        c6.setFont(new Font("Raleway",Font.BOLD,16));
        c6.setBounds(350,580,200,30);
        add(c6);

        JCheckBox c7 = new JCheckBox("I hereby declare that the above entered details correct to the best of my knowledge.",true);
        c7.setBackground(new Color(215,252,252));
        c7.setFont(new Font("Raleway",Font.BOLD,12));
        c7.setBounds(100,680,600,20);
        add(c7);

        //FormNo
        JLabel lFormNo=new JLabel("Form No :");
        lFormNo.setFont(new Font("Raleway",Font.BOLD,14));
        lFormNo.setBounds(690, 10, 120, 30);
        add(lFormNo);

        JLabel lf = new JLabel(formNo);
        lf.setFont(new Font("Raleway", Font.BOLD, 14));
        lf.setBounds(780, 10, 200, 30);
        add(lf);
        //submit
        s= new JButton("Submit");
        s.setFont(new Font("Raleway",Font.BOLD,14));
        s.setBackground(Color.BLACK);
        s.setForeground(Color.WHITE);
        s.setBounds(250, 720, 100, 30);
        add(s);
        s.addActionListener(this);

        //cancel
        c= new JButton("Cancel");
        c.setFont(new Font("Raleway",Font.BOLD,14));
        c.setBackground(Color.BLACK);
        c.setForeground(Color.WHITE);
        c.setBounds(500, 720, 100, 30);
        add(c);
        c.addActionListener(this);





        getContentPane().setBackground(new Color(215,252,252));
        setSize(850,800);
        setUndecorated(true);
        setLayout(null);
        setLocation(400,20);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
            String aType = null;
            if(r1.isSelected()){
                aType = "Saving Account";
            }
            else if(r2.isSelected()){
                aType = "Fixed Desposit Account";
            }
            else if (r3.isSelected())
            {
                aType = "Current Account";
            } else if (r4.isSelected()) {

                aType = "Recurring Deposit Account";
            }

            Random ran = new Random();
            long first7 = (ran.nextLong() % 90000000L)+1409963000000000L;
            String cardNo =""+Math.abs(first7);
            long first3= (ran.nextLong()%9000L)+1000L;
            String pin =""+Math.abs(first3);
            String fac="";
            if(c1.isSelected()) fac += "ATM CARD ";
            if(c2.isSelected()) fac += "Internet Banking ";
            if(c3.isSelected()) fac += "Mobile Banking ";
            if(c4.isSelected()) fac += "EMAIL Alerts ";
            if(c5.isSelected()) fac += "Cheque Book ";
            if(c6.isSelected()) fac += "E-Statement ";
            try
            {
                if(e.getSource()==s ){
                    if(aType == null) {
                        JOptionPane.showMessageDialog(null, "Please select an Account Type");
                    }

                    else {
                        Con c1 = new Con();
                        String q1="insert  into signupthree values('"+formNo+"','"+aType+"','"+cardNo+"','"+pin+"','"+fac+"')";
                        String q2="insert into login values('"+formNo+"','"+cardNo+"','"+pin+"')";
                        c1.statement.executeUpdate(q1);
                        c1.statement.executeUpdate(q2);
                        JOptionPane.showMessageDialog(null, "Card Number: "+cardNo+"\n Pin:"+pin);
                        setVisible(false);
                        new Deposit(pin);
                    }

                }
                else if(e.getSource()==c)
                {
                    System.exit(0);
                }
            {

            }
            }catch(Exception ex)
            {
                ex.printStackTrace();
            }

    }

    public static void main(String[] args) {
        new Signup3("");
    }
}
