import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;


public class DataAppl {
    static final String dataFile = "invoice.data";
    static final double[] prices = { 19.99, 9.99, 15.99, 3.99, 4.99 };
    static final int[] units = { 21, 8, 13, 43, 50 };
    static final String[] items = { "item1", "item2", "item3", "item4", "item5" };


    public static void main(String[] args) throws Exception {
        writeData();
        readData();
        String str = "hello";
        System.out.println(str.getClass());
    }


    private static void readData() throws Exception {
        double price;
        int unit;
        String item;
        double total = 0;
        try (DataInputStream in = new DataInputStream(new BufferedInputStream(new FileInputStream(dataFile)))) {


            try {
                while (true) {
                    price = in.readDouble();
                    unit = in.readInt();
                    item = in.readUTF();
                    System.out.format("you orderd %d units of %s at $%.2f\n", unit, item, price);
                    total += unit * price;
                }
            } catch (EOFException e) {
                // end file
            }
        }
        System.out.printf("\nTotal sum is %.2f $\n", total);
    }


    private static void writeData() throws Exception {
        try (DataOutputStream out = new DataOutputStream(new BufferedOutputStream(new FileOutputStream(dataFile)))) {
            for (int i = 0; i < prices.length; i++) {
                out.writeDouble(prices[i]);
                out.writeInt(units[i]);
                out.writeUTF(items[i]);
            }
        }


    }


}
