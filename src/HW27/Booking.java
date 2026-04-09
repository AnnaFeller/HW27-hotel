package HW27;

import java.io.*;
import java.time.LocalDate;
import java.util.List;

public class Booking implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    private static int count  = 1;

    private int booking;
    private Guest guest;
    private Room room;
    private LocalDate checkIn;
    private LocalDate checkOut;

    public Booking(int booking, Guest guest, Room room, LocalDate checkIn, LocalDate checkOut) {
        this.booking = booking;
        this.guest = guest;
        this.room = room;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
    }

    @Override
    public String toString() {
        return "Booking{" +
                "booking=" + booking +
                ", guest=" + guest +
                ", room=" + room +
                ", checkIn=" + checkIn +
                ", checkOut=" + checkOut +
                '}';
    }

    public Room getRoom(){return room;}
    public double getPrice(){
        long days = checkOut.toEpochDay() - checkIn.toEpochDay();
    return  days* room.getType().getPricePerNight();
    }

public static void saveBooking(List<Booking>list) throws IOException {
    try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("bookings.data"))){
        out.writeObject(list);
    }
}

public static List<Booking> loadBooking() throws IOException,ClassNotFoundException {
    try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("bookings.data"))) {
return (List<Booking>) in.readObject();
    }

}


}
