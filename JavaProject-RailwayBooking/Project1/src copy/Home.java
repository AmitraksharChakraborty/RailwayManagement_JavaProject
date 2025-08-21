import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class Home extends JFrame implements ActionListener{
    
    public Home(){
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);


          Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int width = (int) screenSize.getWidth();
        int height = (int) screenSize.getHeight();

        
        ImageIcon icon= new ImageIcon(getClass().getResource("Icons/Rail_front.png"));

         
        Image image = icon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
        ImageIcon scaledIcon = new ImageIcon(image);

       JLabel background = new JLabel(scaledIcon);
        background.setBounds(0, 0, width, height);
        add(background);

    JLabel heading =new JLabel("INDIAN RAILWAY WELCOMES YOU");
    heading.setBounds(500,40,1000,40);
    heading.setForeground(Color.RED);
    heading.setFont(new Font("Tahoma", Font.PLAIN,36));
    background.add(heading);

    JMenuBar menubar = new JMenuBar();
    setJMenuBar(menubar);

    JMenu details = new JMenu("DETAILS");
    menubar.add(details);

    JMenuItem traindetails = new JMenu("TRAIN DETAILS");
    details.add(traindetails);

     JMenuItem customerdetails = new JMenu(" ADD CUSTOMER DETAILS");
    details.add(customerdetails);

     JMenuItem reservationdetails = new JMenu("ADD RESERVATION DETAILS");
    details.add(reservationdetails);


 JMenuItem booktrains = new JMenu("BOOK YOUR TRAIN");
    details.add(booktrains);


     JMenuItem journeydetails = new JMenu("CHECK YOUR JOURNEY DETAILS");
    details.add(journeydetails);


     JMenuItem ticketcancel = new JMenu("CANCEL TICKET");
    details.add(ticketcancel);

    JMenu ticket = new JMenu("YOUR TICKET");
    menubar.add(ticket);

    JMenuItem pnr = new JMenu("CHECK YOUR PNR");
    ticket.add(pnr);





        setVisible(true);
       
    }
    public void actionPerformed(ActionEvent ae){
        
    }

    public static void main(String[] args) {
        new Home();
    }
    
}
