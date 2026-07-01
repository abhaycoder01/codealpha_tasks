
public class Room {
    private int roomNo;
    private String category;
    private double price;
    private boolean available = true;

    public Room(int roomNo, String category, double price) {
        this.roomNo = roomNo;
        this.category = category;
        this.price = price;
    }

    public int getRoomNo() { return roomNo; }
    public String getCategory() { return category; }
    public double getPrice() { return price; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }
}
