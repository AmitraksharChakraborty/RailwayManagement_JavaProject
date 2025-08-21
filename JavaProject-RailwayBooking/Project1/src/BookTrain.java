import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;
import java.util.Random;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
//import com.toedter.calendar.*;





public class BookTrain extends JFrame implements ActionListener {
    JTextField  tadhar;
    JLabel tname,tnationality, taddress, tphone, rbmale, rbfemale, ntname, lbltname,tdate, lblgender,tgender,lbltnumber,ntnumber;
    JButton train, booktrain, fetchButton;
    Choice source, destination;

    public BookTrain(){
        getContentPane().setBackground(Color.white);
        setLayout(null);
        

        JLabel heading = new JLabel("BOOK YOUR TRAIN");
        heading.setBounds(450,20,500,35);
        heading.setFont(new Font("Tahoma", Font.PLAIN, 32));
        heading.setForeground(Color.BLUE);
        add(heading);


        JLabel lbladhar = new JLabel("ADHAR NUMBER");
        lbladhar.setBounds(60,80,150,25);
        lbladhar.setFont(new Font("Tahoma", Font.PLAIN, 20));
        lbladhar.setForeground(Color.black);
        add(lbladhar);

         tadhar = new JTextField();
        tadhar.setBounds(230,80,150,30);
        add(tadhar);

         fetchButton= new JButton("FETCH YOURS");
        fetchButton.setBackground(Color.blue);
        fetchButton.setForeground(Color.white);
        fetchButton.setBounds(380,80,150,30);
        fetchButton.addActionListener(this);
        add(fetchButton);




        JLabel lblname = new JLabel("NAME");
        lblname.setBounds(60,130,150,25);
        lblname.setFont(new Font("Tahoma", Font.PLAIN, 20));
        lblname.setForeground(Color.black);
        add(lblname);

         tname = new JLabel();
        tname.setBounds(230,130,150,30);
        add(tname);


        JLabel lblnationality = new JLabel("NATIONALITY");
        lblnationality.setBounds(60,180,150,25);
        lblnationality.setFont(new Font("Tahoma", Font.PLAIN, 20));
        lblnationality.setForeground(Color.black);
        add(lblnationality);

         tnationality = new JLabel();
        tnationality.setBounds(230,180,150,30);
        add(tnationality);


        


        JLabel lbladdress = new JLabel("YOUR ADDRESS");
        lbladdress.setBounds(60,230,150,25);
        lbladdress.setFont(new Font("Tahoma", Font.PLAIN, 20));
        lbladdress.setForeground(Color.black);
        add(lbladdress);

         taddress = new JLabel();
        taddress.setBounds(230,230,150,30);
        add(taddress);

        lblgender = new JLabel("YOUR GENDER");
        lblgender.setBounds(60,280,150,25);
        lblgender.setFont(new Font("Tahoma", Font.PLAIN, 20));
        lblgender.setForeground(Color.black);
        add(lblgender);


         tgender = new JLabel();
        tgender.setBounds(230,280,150,30);
        tgender.setForeground(Color.white);
        add(tgender);


         JLabel lblsource = new JLabel("YOUR SOURCE");
        lblsource.setBounds(60,330,150,25);
        lblsource.setFont(new Font("Tahoma", Font.PLAIN, 20));
        lblsource.setForeground(Color.black);
        add(lblsource);


         source= new Choice();
        source.setBounds(230,330,150,25);
        add(source);


         JLabel lbldestination = new JLabel("YOUR DESTINATION");
        lbldestination.setBounds(60,380,210,25);
        lbldestination.setFont(new Font("Tahoma", Font.PLAIN, 20));
        lbldestination.setForeground(Color.black);
        add(lbldestination);


         destination= new Choice();
        destination.setBounds(300,380,180,25);
        add(destination);


        try {

            Conn c= new Conn();
            String query= "select * from train";
             ResultSet rs= c.s.executeQuery(query);


             while(rs.next()){
                source.add(rs.getNString("source"));
                destination.add(rs.getNString("destination"));

             }
            
        } catch (Exception e) {
            e.printStackTrace();
        }        

        /*JLabel lblphone = new JLabel("YOUR PHONE NO:");
        lblphone.setBounds(230,330,150,25);
        lblphone.setForeground(Color.black);
        add(lblphone);

         tphone = new JLabel();
        tphone.setBounds(230,330,150,30);
        add(tphone); */

         train = new JButton("KNOW YOUR TRAIN");
        train.setBackground(Color.blue);
        train.setForeground(Color.white);
        train.setBounds(480,380,190,20);
        train.addActionListener(this);
        add(train); 



         lbltname = new JLabel("TRAIN NAME");
        lbltname.setBounds(60,430,150,25);
        lbltname.setFont(new Font("Tahoma", Font.PLAIN, 20));
        lbltname.setForeground(Color.black);
        add(lbltname);

         ntname = new JLabel();
        ntname.setBounds(230,430,150,30);
        ntname.setForeground(Color.white);
        add(ntname);


          lbltnumber = new JLabel("TRAIN NUMBER");
        lbltnumber.setBounds(60,490,150,25);
        lbltnumber.setFont(new Font("Tahoma", Font.PLAIN, 20));
        lbltnumber.setForeground(Color.black);
        add(lbltnumber);

         ntnumber = new JLabel();
        ntnumber.setBounds(230,490,150,30);
        ntnumber.setForeground(Color.white);
        add(ntnumber);



        JLabel lbldate = new JLabel("TRAVEL DATE");
        lbldate.setBounds(60,530,150,25);
        lbldate.setFont(new Font("Tahoma", Font.PLAIN, 20));
        lbldate.setForeground(Color.black);
        add(lbldate);

         tdate = new JLabel();
        tdate.setBounds(230,530,150,30);
        add(ntname);


        booktrain = new JButton("CONFIRM BOOKING");
        booktrain.setBackground(Color.blue);
        booktrain.setForeground(Color.white);
        booktrain.setBounds(230,650,200,50);
        booktrain.addActionListener(this);
        add(booktrain);

    
    
        


        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int width = (int) screenSize.getWidth();
        int height = (int) screenSize.getHeight();

        ImageIcon icon= new ImageIcon(getClass().getResource("Icons/Book_train.png"));

         
        Image image = icon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
        ImageIcon scaledIcon = new ImageIcon(image);

       JLabel background = new JLabel(scaledIcon);
        background.setBounds(0, 0, width, height);
        add(background);


        




        setLayout(null);
        setSize(1100,700);
        setLocation(300,150);
        setVisible(true);


        


    }
    public void actionPerformed(ActionEvent ae){

        if(ae.getSource()==fetchButton){

            String adhar= tadhar.getText();
        try {
            Conn conn = new Conn();
            //DML command chalachhi tai ekhane execute cholbe na..

            String query= "select * from passengers where adhar='"+adhar+"'";

           ResultSet rs=  conn.s.executeQuery(query);

           if(rs.next()){
                tname.setText(rs.getString("name"));
                tnationality.setText(rs.getString("nationality")); 
                taddress.setText(rs.getString("address")); 
                 tgender.setText(rs.getString("gender"));
           }else{
                JOptionPane.showMessageDialog(null,"User does not exsist");
           }
            

        
        } catch (Exception e) {
            e.getStackTrace();
        } 
    }else  if(ae.getSource()==train){

            String src= source.getSelectedItem();
            String dest= destination.getSelectedItem(); 
        try {
            Conn conn = new Conn();
            //DML command chalachhi tai ekhane execute cholbe na..

            String query= "select * from train where source='"+src+"' and destination='"+dest+"'";

           ResultSet rs=  conn.s.executeQuery(query);

           if(rs.next()){
                ntname.setText(rs.getString("t_name"));
                ntnumber.setText(rs.getString("t_number"));
                
           }else{
                JOptionPane.showMessageDialog(null,"NO TRAIN FOUNDS");
           }

           }catch (Exception e) {
            e.getStackTrace();
           }
        }else{
            Random random =new Random();

             String adhar=tadhar.getText();
             String name= tname.getText();
            String nationality= tnationality.getText();
            String address= taddress.getText();
            String tname= ntname.getText();
           String tnumber=ntnumber.getText();
            String src= source.getSelectedItem();
           String dest= destination.getSelectedItem();


       try {
            Conn conn = new Conn();
            //DML command chalachhi tai ekhane execute cholbe na..

            String query= "insert into reservation values('PNR"+random.nextInt(100000)+"','TIC-"+random.nextInt(1000)+"','"+adhar+"', '"+name+"', '"+nationality+"', '"+address+"', '"+tname+"', '"+tnumber+"', '"+src+"', '"+dest+"')";

              conn.s.executeUpdate(query);

              JOptionPane.showMessageDialog(null, "Ticket succesfully Booked");
              setVisible(false);

          

           }catch (Exception e) {
            e.getStackTrace();
           }
        }
    

        }
    


    public static void main(String[] args) {
        new BookTrain();
    }
}


