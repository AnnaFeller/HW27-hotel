package HW27;

import java.io.Serial;
import java.io.Serializable;

public class Room implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    private int roomNumber;
    private RoomType type;
    private boolean available;

    public Room(int roomNumber, RoomType type, boolean available) {
        this.roomNumber = roomNumber;
        this.type = type;
        this.available = available;
    }


    public int getRoomNumber() {
        return roomNumber;
    }

    @Override
    public String toString() {
        return "Room{" +
                "roomNumber=" + roomNumber +
                ", type=" + type +
                ", available=" + available +
                '}';
    }

    public boolean isAvailable(){return available;}
    public RoomType getType(){return type;}

}
