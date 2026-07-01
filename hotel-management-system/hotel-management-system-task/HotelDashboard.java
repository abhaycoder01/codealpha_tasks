
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;
import java.util.*;

public class HotelDashboard extends JFrame {
    private DefaultTableModel model;
    private java.util.List<Room> rooms = new ArrayList<>();

    public HotelDashboard() {
        setTitle("THE PARADISE INN");
        setSize(1100,650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        rooms.add(new Room(101,"Standard",2000));
        rooms.add(new Room(201,"Deluxe",3500));
        rooms.add(new Room(301,"Suite",6000));

        JPanel header = new JPanel();
        header.setBackground(new Color(30,41,59));
        JLabel title = new JLabel("THE PARADISE INN - HOTEL MANAGEMENT SYSTEM");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial",Font.BOLD,24));
        header.add(title);
        add(header, BorderLayout.NORTH);

        JPanel left = new JPanel(new GridLayout(8,1,10,10));
        JTextField name = new JTextField();
        JTextField phone = new JTextField();
        JComboBox<String> roomBox = new JComboBox<>(
            new String[]{"101 Standard","201 Deluxe","301 Suite"});

        JButton book = new JButton("Book Room");
        JButton cancel = new JButton("Cancel Booking");
        JButton save = new JButton("Save CSV");

        left.add(new JLabel("Customer Name"));
        left.add(name);
        left.add(new JLabel("Phone"));
        left.add(phone);
        left.add(new JLabel("Room"));
        left.add(roomBox);
        left.add(book);
        left.add(cancel);

        add(left, BorderLayout.WEST);

        model = new DefaultTableModel(
            new String[]{"Name","Phone","Room","Price"},0);

        JTable table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel south = new JPanel();
        south.add(save);
        add(south, BorderLayout.SOUTH);

        book.addActionListener(e -> {
            String n = name.getText();
            String p = phone.getText();
            if(n.isEmpty() || p.isEmpty()){
                JOptionPane.showMessageDialog(this,"Fill all details");
                return;
            }

            String room = roomBox.getSelectedItem().toString();
            String price = room.contains("101") ? "₹2000"
                    : room.contains("201") ? "₹3500" : "₹6000";

            model.addRow(new Object[]{n,p,room,price});
            JOptionPane.showMessageDialog(this,"Booking Successful");

            name.setText("");
            phone.setText("");
        });

        cancel.addActionListener(e -> {
            int row = table.getSelectedRow();
            if(row >= 0){
                model.removeRow(row);
            }
        });

        save.addActionListener(e -> {
            try(PrintWriter pw = new PrintWriter(
                    new FileWriter("bookings.csv"))){

                pw.println("Name,Phone,Room,Price");
                for(int i=0;i<model.getRowCount();i++){
                    pw.println(model.getValueAt(i,0)+","+
                            model.getValueAt(i,1)+","+
                            model.getValueAt(i,2)+","+
                            model.getValueAt(i,3));
                }
                JOptionPane.showMessageDialog(this,
                        "Saved to bookings.csv");
            }catch(Exception ex){
                ex.printStackTrace();
            }
        });
    }
}
