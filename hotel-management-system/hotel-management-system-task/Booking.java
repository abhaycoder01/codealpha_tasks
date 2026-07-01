
public class Booking {
    private String customerName;
    private String phone;
    private Room room;

    public Booking(String customerName, String phone, Room room) {
        this.customerName = customerName;
        this.phone = phone;
        this.room = room;
    }

    public String getCustomerName() { return customerName; }
    public String getPhone() { return phone; }
    public Room getRoom() { return room; }
}
