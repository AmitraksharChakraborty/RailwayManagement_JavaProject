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

    JMenuItem traindetails = new JMenuItem("TRAIN DETAILS");
    traindetails.addActionListener(this);
    details.add(traindetails);

     JMenuItem customerdetails = new JMenuItem("ADD CUSTOMER DETAILS");
     customerdetails.addActionListener(this);
    details.add(customerdetails);

     JMenuItem reservationdetails = new JMenuItem("ADD RESERVATION DETAILS");
    details.add(reservationdetails);


 JMenuItem booktrains = new JMenuItem("BOOK YOUR TRAIN");
 booktrains.addActionListener(this);
    details.add(booktrains);


     JMenuItem journeydetails = new JMenuItem("CHECK YOUR JOURNEY DETAILS");
     journeydetails.addActionListener(this);
    details.add(journeydetails);


     JMenuItem ticketcancel = new JMenuItem("CANCEL TICKET");
      ticketcancel.addActionListener(this);
    details.add(ticketcancel);

    JMenu ticket = new JMenu("YOUR TICKET");
    
    menubar.add(ticket);

    JMenuItem pnr = new JMenuItem("CHECK YOUR PNR");
    pnr.addActionListener(this);
    ticket.add(pnr);





        setVisible(true);
       
    }
    public void actionPerformed(ActionEvent ae){
        String text = ae.getActionCommand();
        if(text.equals("ADD CUSTOMER DETAILS")){
            new AddCustomer();
        }else if(text.equals("TRAIN DETAILS")){
            new train_info();
        }else if (text.equals("BOOK YOUR TRAIN")) {
            new BookTrain();
            
        }else if(text.equals("CHECK YOUR JOURNEY DETAILS")){
            new Journey_details();
        }else if(text.equals("CANCEL TICKET")){
            new Cancel();
        }else if (text.equals("CHECK YOUR PNR")) {
            new BoardingPass();
            
        }
    }

    public static void main(String[] args) {
        new Home();
    }
    
}
