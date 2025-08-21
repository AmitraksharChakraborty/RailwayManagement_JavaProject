import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.util.Vector;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;

public class Journey_details extends JFrame implements ActionListener {
    JTable table;
    JTextField pnr;
    JButton show;

    public Journey_details(){


        getContentPane().setBackground(Color.white);
        setLayout(null);

        JLabel lblpnr= new JLabel("PNR Details");
        lblpnr.setFont(new Font("Tahoma", Font.PLAIN,16));
        lblpnr.setBounds(50,50,100,25);
        add(lblpnr);

        pnr =new JTextField();
        pnr.setBounds(160, 50,120,25);
        add(pnr);

        show= new JButton("Show details");
        show.setBackground(Color.BLACK);
        show.setForeground(Color.white);
        show.setBounds(290,50,120,25);
        show.addActionListener(this);
        add(show);


         table = new JTable();

        
        JScrollPane jsp = new JScrollPane(table);
        jsp.setBounds(0,100,800,150);
        add(jsp);

       setSize(800,500);
       setLocation(400, 150);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent ae){

        try {
            Conn conn = new Conn();
            ResultSet rs= conn.s.executeQuery("select * from reservation where PNR= '"+pnr.getText()+"'");

            if(!rs.isBeforeFirst()){
                JOptionPane.showMessageDialog(null, "Invalid PNR");
                return;
            }
           // table.setModel(DbUtils.resultsetToTableModel(rs));

           //Get metadata for column names
            ResultSetMetaData metaData = rs.getMetaData();
            int columnCount = metaData.getColumnCount();

            // Column names
            Vector<String> columnNames = new Vector<>();
            for (int i = 1; i <= columnCount; i++) {
                columnNames.add(metaData.getColumnName(i));
            }

            // Data rows
            Vector<Vector<Object>> data = new Vector<>();
            while (rs.next()) {
                Vector<Object> row = new Vector<>();
                for (int i = 1; i <= columnCount; i++) {
                    row.add(rs.getObject(i));
                }
                data.add(row);
            }

            // Set table model
            table.setModel(new javax.swing.table.DefaultTableModel(data, columnNames));

            
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public static void main(String[] args) {
        new Journey_details();
    }
    
}
