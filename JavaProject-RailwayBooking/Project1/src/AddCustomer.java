import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JRadioButton;
import javax.swing.JTextField;


public class AddCustomer extends JFrame implements ActionListener {
    JTextField tname, tnationality, tadhar, taddress, tphone;
    JRadioButton rbmale, rbfemale;

    public AddCustomer(){
        

        JLabel heading = new JLabel("ADD CUSTOMER DETAILS");
        heading.setBounds(250,20,500,35);
        heading.setFont(new Font("Tahoma", Font.PLAIN, 32));
        heading.setForeground(Color.BLUE);
        add(heading);


        JLabel lblname = new JLabel("NAME");
        lblname.setBounds(60,80,150,25);
        lblname.setFont(new Font("Tahoma", Font.PLAIN, 20));
        lblname.setForeground(Color.black);
        add(lblname);

         tname = new JTextField();
        tname.setBounds(230,80,150,30);
        add(tname);


        JLabel lblnationality = new JLabel("NATIONALITY");
        lblnationality.setBounds(60,130,150,25);
        lblnationality.setFont(new Font("Tahoma", Font.PLAIN, 20));
        lblnationality.setForeground(Color.black);
        add(lblnationality);

         tnationality = new JTextField();
        tnationality.setBounds(230,130,150,30);
        add(tnationality);


        JLabel lbladhar = new JLabel("ADHAR NUMBER");
        lbladhar.setBounds(60,180,150,25);
        lbladhar.setFont(new Font("Tahoma", Font.PLAIN, 20));
        lbladhar.setForeground(Color.black);
        add(lbladhar);

         tadhar = new JTextField();
        tadhar.setBounds(230,180,150,30);
        add(tadhar);


        JLabel lbladdress = new JLabel("YOUR ADDRESS");
        lbladdress.setBounds(60,230,150,25);
        lbladdress.setFont(new Font("Tahoma", Font.PLAIN, 20));
        lbladdress.setForeground(Color.black);
        add(lbladdress);

         taddress = new JTextField();
        taddress.setBounds(230,230,150,30);
        add(taddress);

        JLabel lblgender = new JLabel("YOUR GENDER");
        lblgender.setBounds(60,280,150,25);
        lblgender.setFont(new Font("Tahoma", Font.PLAIN, 20));
        lblgender.setForeground(Color.black);
        add(lblgender);

        ButtonGroup gendergroup = new ButtonGroup();

         rbmale = new JRadioButton("MALE");
        rbmale.setBounds(220,280,70,25);
        rbmale.setBackground(Color.white);
        gendergroup.add(rbmale);
        add(rbmale);

         rbfemale = new JRadioButton("FEMALE");
        rbfemale.setBounds(300,280,90,25);
        rbfemale.setBackground(Color.white);
        gendergroup.add(rbfemale);
        add(rbfemale);


        JLabel lblphone = new JLabel("YOUR PHONE NO:");
        lblphone.setBounds(60,330,170,25);
        lblphone.setFont(new Font("Tahoma", Font.PLAIN, 20));
        lblphone.setForeground(Color.black);
        add(lblphone);

         tphone = new JTextField();
        tphone.setBounds(230,330,150,30);
        add(tphone);

        JButton save = new JButton("SAVE");
        save.setBackground(Color.blue);
        save.setForeground(Color.white);
        save.setBounds(230,380,150,30);
        save.addActionListener(this);
        add(save);


        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int width = (int) screenSize.getWidth();
        int height = (int) screenSize.getHeight();

        ImageIcon icon= new ImageIcon(getClass().getResource("Icons/Customer_train.jpg"));

         
        Image image = icon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
        ImageIcon scaledIcon = new ImageIcon(image);

       JLabel background = new JLabel(scaledIcon);
        background.setBounds(0, 0, width, height);
        add(background);




        setLayout(null);
        setSize(900,600);
        setLocation(300,150);
        setVisible(true);


        


    }
    public void actionPerformed(ActionEvent ae){
        String name= tname.getText();
        String nationality= tnationality.getText();
        String phone= tphone.getText();
        String address= taddress.getText();
        String adhar= tadhar.getText();
        String gender=null;
        if(rbmale.isSelected()){
            gender="MALE";
        }else{
            gender="FEMALE";
        }
        try {
            Conn conn = new Conn();
            //DML command chalachhi tai ekhane execute cholbe na..

            String query= "insert into passengers values('"+name+"','"+nationality+"', '"+adhar+"', '"+address+"', '"+gender+"', '"+phone+"')";

            conn.s.executeUpdate(query);
            JOptionPane.showMessageDialog(null,"Customer Details Added Sucessfully.. Thank you.");

            setVisible(false);
        } catch (Exception e) {
            e.getStackTrace();
        }
    }

    public static void main(String[] args) {
        new AddCustomer();
    }
}
