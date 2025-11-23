package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Signup2 extends JFrame implements ActionListener {
    JTextField textPan,textAdhar;
    JButton next;
    JRadioButton r1,r2,e1,e2;
    JComboBox<String> combobox ,combobox2,combobox3,combobox4,combobox5;
    String formno;
    Signup2(String first)
    {
        super("APPLICATION FORM");


        ImageIcon i1= new ImageIcon(ClassLoader.getSystemResource("icon/bank.png"));
        Image i2= i1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        ImageIcon i3= new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(150,5,100,100);
        add(image);

        this.formno=first;

        JLabel l1=new JLabel("Page 2 :-");
        l1.setFont(new Font("Raleway",Font.BOLD,22));
        l1.setBounds(300,30,600,40);
        add(l1);

        JLabel l2=new JLabel("Additional Details");
        l2.setFont(new Font("Raleway",Font.BOLD,22));
        l2.setBounds(300,60,600,40);
        add(l2);
        //Religion
        JLabel lReligion=new JLabel("Religion :");
        lReligion.setFont(new Font("Raleway",Font.BOLD,18));
        lReligion.setBounds(100,120,100,30);
        add(lReligion);

        String[] religion ={
                "Hindu","Muslim","Sikh","Christian","Other"
        };
        combobox= new JComboBox<>(religion);
        combobox.setBackground(new Color(252,208,76));
        combobox.setFont(new Font("Raleway",Font.BOLD,18));
        combobox.setBounds(350,120,320,30);
        add(combobox);

        //Category:
        JLabel lCategory=new JLabel("Category :");
        lCategory.setFont(new Font("Raleway",Font.BOLD,18));
        lCategory.setBounds(100,170,100,30);
        add(lCategory);
        String[] category =
                {
                        "General","OBC","SC","ST","Other"
                };
        combobox2= new JComboBox<>(category);
        combobox2.setBackground(new Color(252,208,76));
        combobox2.setFont(new Font("Raleway",Font.BOLD,18));
        combobox2.setBounds(350,170,320,30);
        add(combobox2);

        //Income:
        JLabel lIncome=new JLabel("Income :");
        lIncome.setFont(new Font("Raleway",Font.BOLD,18));
        lIncome.setBounds(100,220,100,30);
        add(lIncome);
        String[] income =
                {
                        "Null","<1,50,000","<2,50,000","5,00,000","upto 10,00,000","Above 10,00,000"
                };
        combobox3= new JComboBox<>(income);
        combobox3.setBackground(new Color(252,208,76));
        combobox3.setFont(new Font("Raleway",Font.BOLD,18));
        combobox3.setBounds(350,220,320,30);
        add(combobox3);
        //Education
        JLabel lEducation=new JLabel("Education :");
        lEducation.setFont(new Font("Raleway",Font.BOLD,18));
        lEducation.setBounds(100,270,150,30);
        add(lEducation);
        String[] education =
                {
                        "Non-Graduate","Graduate","Post-Graduate","Doctrate","Others"
                };
        combobox4= new JComboBox<>(education);
        combobox4.setBackground(new Color(252,208,76));
        combobox4.setFont(new Font("Raleway",Font.BOLD,18));
        combobox4.setBounds(350,270,320,30);
        add(combobox4);

        //Occupation:
        JLabel lOccupation=new JLabel("Occupation :");
        lOccupation.setFont(new Font("Raleway",Font.BOLD,18));
        lOccupation.setBounds(100,320,150,30);
        add(lOccupation);
        String[] occupation =
                {
                        "Salaried","Self-Employed","Business","Student","Retired","Others"
                };
        combobox5= new JComboBox<>(occupation);
        combobox5.setBackground(new Color(252,208,76));
        combobox5.setFont(new Font("Raleway",Font.BOLD,18));
        combobox5.setBounds(350,320,320,30);
        add(combobox5);
        //Pan no
        JLabel lPan=new JLabel("PAN Number :");
        lPan.setFont(new Font("Raleway",Font.BOLD,18));
        lPan.setBounds(100,390,150,30);
        add(lPan);

        textPan = new JTextField();
        textPan.setFont(new Font("Raleway",Font.BOLD,18));
        textPan.setBounds(350,390,320,30);
        add(textPan);

        //Adhaar number:
        JLabel lAdhar=new JLabel("Aadhaar Number :");
        lAdhar.setFont(new Font("Raleway",Font.BOLD,18));
        lAdhar.setBounds(100,440,300,30);
        add(lAdhar);
        textAdhar = new JTextField();
        textAdhar.setFont(new Font("Raleway",Font.BOLD,18));
        textAdhar.setBounds(350,440,320,30);
        add(textAdhar);
        //Senior citizen
        JLabel lSc=new JLabel("Senior Citizen :");
        lSc.setFont(new Font("Raleway",Font.BOLD,18));
        lSc.setBounds(100,490,300,30);
        add(lSc);

        r1 = new JRadioButton("Yes");
        r1.setFont(new Font("Raleway",Font.BOLD,14));
        r1.setBackground(new Color(252,208,76));
        r1.setBounds(350,490,100,30);
        add(r1);

        r2 = new JRadioButton("No");
        r2.setFont(new Font("Raleway",Font.BOLD,14));
        r2.setBackground(new Color(252,208,76));
        r2.setBounds(460,490,100,30);
        add(r2);
        ButtonGroup bg = new ButtonGroup();
        bg.add(r1);
        bg.add(r2);
        //Existance of account
        JLabel lEa=new JLabel("Existing Account :");
        lEa.setFont(new Font("Raleway",Font.BOLD,18));
        lEa.setBounds(100,540,300,30);
        add(lEa);

        e1 = new JRadioButton("Yes");
        e1.setFont(new Font("Raleway",Font.BOLD,14));
        e1.setBackground(new Color(252,208,76));
        e1.setBounds(350,540,100,30);
        add(e1);

        e2 = new JRadioButton("No");
        e2.setFont(new Font("Raleway",Font.BOLD,14));
        e2.setBackground(new Color(252,208,76));
        e2.setBounds(460,540,100,30);
        add(e2);
        ButtonGroup bg1 = new ButtonGroup();
        bg1.add(e1);
        bg1.add(e2);
        //Form no
        JLabel lFormNo=new JLabel("Form No :");
        lFormNo.setFont(new Font("Raleway",Font.BOLD,14));
        lFormNo.setBounds(690, 10, 120, 30);
        add(lFormNo);

        JLabel lf = new JLabel(formno);
        lf.setFont(new Font("Raleway", Font.BOLD, 14));
        lf.setBounds(780, 10, 200, 30);
        add(lf);
        //next button
        next = new JButton("Next");
        next.setFont(new Font("Raleway",Font.BOLD,14));
        next.setBackground(Color.WHITE);
        next.setForeground(Color.BLACK);
        next.setBounds(570, 640, 100, 30);
        next.addActionListener(this);



        add(next);








        setLayout(null);
        setSize(850,750);
        setUndecorated(true);
        setLocation(450,80);
        getContentPane().setBackground(new Color(252,208,76));

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String rel=(String) combobox.getSelectedItem();//religion
        String cat = (String)combobox2.getSelectedItem();//category
        String inc = (String)combobox3.getSelectedItem();//income
        String edu = (String)combobox4.getSelectedItem();//eduation
        String occ = (String)combobox5.getSelectedItem();//occupation

        String pan = textPan.getText();//pan
        String adhar = textAdhar.getText();//adhaar

        String sCitizen = null;
        if(r1.isSelected())
        {
            sCitizen = "Yes";
        }
        else if(r2.isSelected())
        {
            sCitizen = "No";
        }

        String eAccount = null;
        if(e1.isSelected())
        {
            eAccount = "Yes";
        }
        else if(e2.isSelected())
        {
            eAccount = "No";
        }

        try
        {
            if(textPan.getText().equals("") || textAdhar.getText().equals(""))
            {
                JOptionPane.showMessageDialog(null, "Please enter all the required fields");
            }
            else {
                Con c1 = new Con();
                String q="insert into signuptwo values('"+formno+"' , '"+rel+"' , '"+cat+"' , '"+inc+"' , '"+edu+"' , '"+occ+"' , '"+pan+"' , '"+adhar+"' , '"+sCitizen+"' , '"+eAccount+"')";
                c1.statement.executeUpdate(q);
                new Signup3(formno);
                setVisible(false);
            }
        }
        catch(Exception ex)
        {
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new Signup2("");
    }

}
