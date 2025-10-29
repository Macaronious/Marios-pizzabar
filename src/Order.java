import java.util.ArrayList;
import java.util.Comparator;
import java.io.*;
import java.util.Hashtable;


public class Order {
    // Her laver vi en ArrayListe ved navn ongoingOrders
    static ArrayList<int[]> ongoingOrders = new ArrayList<>();
    // Arraylist for at holde styr på færdiggjorte bestillinger
    static ArrayList<String> finishedOrders = new ArrayList<>();

    // Her laver vi en metode der hedder makeOrder hvor den bliver gemt som 2 int værdier
    public static void makeOrder(int pizzaNumber, int timeForPickup) {
        ongoingOrders.add(new int[]{pizzaNumber, timeForPickup});
        ongoingOrders.sort(Comparator.comparingInt(pizzaOrder -> pizzaOrder[1]));

        currentOrderWriteToFile();
        finishedOrderWriteToFile();
    }

    // Her laver vi en metode der fjerner ordren igen fra vores Ongoing_Orders.txt fil og putter den over i Finished_Orders.txt
    public static void finishOrder() {
        // Assume only first element in ongoingOrders are always finished first
        int[] finishedPizza = ongoingOrders.getFirst();

        // Her fjerner vi den øverste linje fra vores Ongoing_Orders.txt
        ongoingOrders.removeFirst();
        // Her tager vi den tilsvarende ordrer fra Ongoing_Orders.txt og smider den over i Finished_Orders.txt
        finishedOrders.add(Menu.menu.get(finishedPizza[0]));

        // Update the files with finished and ongoing orders
        finishedOrderWriteToFile();
        currentOrderWriteToFile();
    }

    // Kommentar her
    public static void showStatistics() {
        File file = new File("Finished_Orders.txt");

        // Kommentar her
        try (BufferedReader bufReader = new BufferedReader(new FileReader(file))) {

            // Kommentar her
            Hashtable<String, Integer> statistics = new Hashtable<>();

            String line;
            // Kommentar her
            while ((line = bufReader.readLine()) != null) {
                if (!statistics.containsKey(line)) {
                    statistics.put(line, 1);
                } else { //key is in hashtable, add 1 to value
                    statistics.put(line, (statistics.get(line)+1));
                }
            }

            // Kommentar her
            System.out.println("\n------------------------------------- Statistics --------------------------------------");
            for (String key : statistics.keySet()) {
                int val = statistics.get(key);

                System.out.println(key + " sold " + val);
            }
            System.out.println("---------------------------------------------------------------------------------------\n");
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }







    // ---------------------------------------------------------------------
    //                          HELPER FUNCTIONS
    // ---------------------------------------------------------------------
    // Kommentar her
    private static void currentOrderWriteToFile() {
        File file = new File("Ongoing_Orders.txt");

        try (FileWriter writer = new FileWriter(file, false)){
            // Kommentar her
            for (int[] pair : Order.ongoingOrders) {

                String outputString = "";
                // Stringmanipulation for making it look nice
                outputString = String.format("%-3s %-15s %s%n",
                                             (pair[0] + ":"),
                                             Menu.menu.get(pair[0]),
                                             (pair[1] + "min"));
                writer.write(outputString);
            }
            writer.flush();
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Kommentar her
    private static void finishedOrderWriteToFile() {
        File file = new File("Finished_Orders.txt");

        try (FileWriter finishWriter = new FileWriter(file, false)) {
            // Kommentar her
            for (String pizza : Order.finishedOrders) {
                finishWriter.write(pizza + "\n");
            }
            finishWriter.flush();

        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }
}