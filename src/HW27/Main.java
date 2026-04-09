package HW27;

import java.util.List;

public class Main {
    public static void main(String[] args) throws Exception {

        RandomHotelDataGenerator gen = new RandomHotelDataGenerator();
        var types = gen.getRoomType();
        var rooms = gen.getRooms(types);
        var guests = gen.getGuest();
        var bookings = gen.getBooking(guests, rooms); //

        RoomType.saveRoomTypes(types);
        Booking.saveBooking(bookings);

        List<RoomType> loadedTypes = RoomType.loadRoomTypes();
        List<Booking> loadedBookings = Booking.loadBooking();

        System.out.println("loaded roomTypes ");
        loadedTypes.forEach(System.out::println);

        System.out.println("loaded bookings ");
        loadedBookings.forEach(System.out::println);

        HotelService.printAnalytics(loadedBookings, rooms);
    }
}