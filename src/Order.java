import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.io.*;

public class Order {
    static ArrayList<int[]> ongoingOrders = new ArrayList<>();
    static ArrayList<Integer> finishedOrder = new ArrayList<>();

    public static void makeOrder(int pizzaNumber, int timeForPickup) {
        ongoingOrders.add(new int[]{pizzaNumber, timeForPickup});

        ongoingOrders.sort(Comparator.comparingInt(pizzaOrder -> pizzaOrder[1]));

        currentOrderWriteToFile();
    }

    public static void finishOrder() {
    }

    private static void currentOrderWriteToFile() {
        File file = new File("Ongoing_Orders.txt");

        try {
            if (!file.exists()) {
                file.createNewFile();
            }

            try (FileWriter writer = new FileWriter(file, false)){

                for (int[] pair : Order.ongoingOrders) {
                    writer.write(Arrays.toString(pair) + "\n");
                }
                writer.flush();
            }

        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }
}



