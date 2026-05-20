package model;

public class Room {
    private String roomNumber, roomType, status;
    private int capacity, occupied, floor;

    public Room() {}
    public Room(String roomNumber, String roomType, int capacity, int occupied, int floor, String status) {
        this.roomNumber = roomNumber; this.roomType = roomType; this.capacity = capacity;
        this.occupied = occupied; this.floor = floor; this.status = status;
    }

    public String getRoomNumber() { return roomNumber; }
    public void setRoomNumber(String rn) { this.roomNumber = rn; }
    public String getRoomType() { return roomType; }
    public void setRoomType(String rt) { this.roomType = rt; }
    public int getCapacity() { return capacity; }
    public void setCapacity(int c) { this.capacity = c; }
    public int getOccupied() { return occupied; }
    public void setOccupied(int o) { this.occupied = o; }
    public int getFloor() { return floor; }
    public void setFloor(int f) { this.floor = f; }
    public String getStatus() { return status; }
    public void setStatus(String s) { this.status = s; }
}
