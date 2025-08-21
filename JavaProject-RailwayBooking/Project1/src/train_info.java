
import java.awt.Color;
import java.sql.ResultSet;
import java.util.Vector;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import java.sql.ResultSetMetaData;

//import net.proteanit.sql.DbUtils;




public class train_info extends JFrame {
    public train_info(){


        getContentPane().setBackground(Color.white);
        setLayout(null);

        JTable table = new JTable();

        try {
            Conn conn = new Conn();
            ResultSet rs= conn.s.executeQuery("select * from train");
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
        JScrollPane jsp = new JScrollPane(table);
        jsp.setBounds(0,0,800,500);
        add(jsp);

       setSize(800,500);
       setLocation(400, 200);
        setVisible(true);
    }

    public static void main(String[] args) {
        new train_info();
    }
    
}
