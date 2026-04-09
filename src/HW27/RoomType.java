package HW27;

import java.io.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class RoomType implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    private String name;
    private double pricePerNight;
    private int capacity;

    public RoomType(String name, int capacity, double pricePerNight) {
        this.name = name;
        this.capacity = capacity;
        this.pricePerNight = pricePerNight;
    }

    public double getPricePerNight() {
        return pricePerNight;
    }

    public void setPricePerNight(double pricePerNight) {
        this.pricePerNight = pricePerNight;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "RoomType{" +
                "name='" + name + '\'' +
                ", pricePerNight=" + pricePerNight +
                ", capacity=" + capacity +
                '}';
    }

    //----сох. данные------
    public static void saveRoomTypes(List<RoomType> list) throws IOException {
        try (DataOutputStream out = new DataOutputStream(new FileOutputStream("roomtypes.data"))) {
            out.writeInt(list.size());
            for (RoomType rt : list) {
                out.writeInt(rt.getCapacity());
                out.writeDouble(rt.getPricePerNight());
                out.writeUTF(rt.getName());

            }
        }
    }
    //-----читает данные---
public static List<RoomType> loadRoomTypes() throws IOException {
    List<RoomType> list = new ArrayList<>();
    try (DataInputStream in = new DataInputStream(new FileInputStream("roomtypes.data"))) {
        int size = in.readInt(); //читает данные файла
        for (int i = 0; i < size; i++) {
            int capacity = in.readInt();
            double price = in.readDouble();
            String name = in.readUTF();
            list.add(new RoomType(name, capacity, price));
        }


        return list;
    }




}}
