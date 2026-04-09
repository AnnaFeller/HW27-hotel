package HW27;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class HotelService {
    public static void printAnalytics(List<Booking> bookings, List<Room> rooms) {
        //всего брони
        System.out.println("tot bookings-"+ bookings.size());

        // средняя цена
        double avg = bookings.stream()
                .mapToDouble(Booking::getPrice)
                .average()
                .orElse(0);

        System.out.println("av price-"+avg);
    //популярная комната
        String mostPopular = bookings.stream()
                .collect(Collectors.groupingBy(b -> b.getRoom().getType().getName(), Collectors.counting()))
                .entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .get()
                .getKey();

        System.out.println("most pop-"+mostPopular);

        //своб или зан

        long available = rooms.stream().filter(Room::isAvailable).count();
        long occupied = rooms.size() - available;
        System.out.println("ava: " + available);
        System.out.println("occupied: " + occupied);



    }

}
