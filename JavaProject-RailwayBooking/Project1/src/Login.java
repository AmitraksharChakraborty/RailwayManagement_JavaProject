import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import javax.swing.*;

public class Login extends JFrame implements ActionListener{
    JButton reset, submit, close;
      JTextField txtusername;
      JPasswordField txtpassword;
    public Login(){
        setLayout(null);
        setSize(400,250);
        setLocation(600,300);
        setVisible(true);
       
         // setting the username tag..
        JLabel lblusername=new JLabel("USER NAME");
        lblusername.setBounds(20,20,100,20);
        add(lblusername);
 // setting the text filed...
         txtusername = new JTextField();
        txtusername.setBounds(130,20,200,20);
        add(txtusername);
        // setting the password tag...
        JLabel lblpassword= new JLabel("PASSWORD");
        lblpassword.setBounds(20,60,100,20);
        add(lblpassword);
 // setting the text filed...
           txtpassword = new JPasswordField();
        txtpassword.setBounds(130,60,200,20);
        add(txtpassword);

        //setiing the buttons..
         reset =new JButton("RESET");
        reset.setBounds(40,120,120,20);
        reset.addActionListener(this);
        add(reset);
         submit = new JButton("SUBMIT");
        submit.setBounds(190,120,120,20);
        submit.addActionListener(this);
        add(submit);
         close= new JButton("CLOSE");
        close.setBounds(120,160,120,20);
        close.addActionListener(this);
        add(close);

    }
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()== submit){
          String  username= txtusername.getText();
          String password= txtpassword.getText();
          try {
            Conn c= new Conn();

            String query= "select * from login where username = '"+username+"' and password ='"+password+"'";
            ResultSet rs= c.s.executeQuery(query);

            if(rs.next()){
                new Home();
                setVisible(false);
            }else{
                JOptionPane.showMessageDialog(null, "Invalid Username or passward");
                setVisible(false);
            }
              
          } catch (Exception e) {
            e.printStackTrace();
          }
        }else if(ae.getSource()== close){
            setVisible(false);
        }else if(ae.getSource()== reset){
            txtusername.setText("");
            txtpassword.setText("");
        }
    }

    public static void main(String[] args) {
        new Login();
    }
} 
