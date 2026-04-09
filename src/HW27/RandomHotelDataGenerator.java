package HW27;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class RandomHotelDataGenerator {
    public List<RoomType> getRoomType() {
        return List.of(
                new RoomType("stan", 100, 2),
                new RoomType("del", 200, 3),
                new RoomType("suite", 400, 5)
        );
    }

    public List<Room> getRooms(List<RoomType> types) {
        List<Room> rooms = new ArrayList<>();
        Random random = new Random();

        for (int i = 0; i <= 15; i++) {
            RoomType type = types.get(random.nextInt(types.size()));
            rooms.add(new Room(i, type, random.nextBoolean()));
        }
        return rooms;
    }

    public List<Guest> getGuest() {
        List<Guest> list = new ArrayList<>();
        for (int i = 0; i <= 10; i++) {
            list.add(new Guest(i, "guest" + i, "g" + i + "@gmail.com", "1234"));
        }
        return list;
    }

    public List<Booking> getBooking(List<Guest> guests, List<Room> rooms) {
        List<Booking> bookingList = new ArrayList<>();
        Random random = new Random();

        for (int i = 0; i < 20; i++) {
            Guest guest = guests.get(random.nextInt(guests.size()));
            Room r = rooms.get(random.nextInt(rooms.size()));
            bookingList.add(new Booking(i,guest, r, LocalDate.now(), LocalDate.now().plusDays(random.nextInt(5) + 1)
            ));
        }
        return bookingList;


    }


}
