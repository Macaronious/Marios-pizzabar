import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {

    public static void main(String[]  args) throws FileNotFoundException {

        Scanner scan = new Scanner(System.in);

        Boolean isRunning = true;

        while(isRunning) {
            System.out.println("Vælg en af følgende muligheder!");
            System.out.println("1: Vis menu \n2: Lav bestilling \n3: Fjern bestilling \n4: Se statistikker");
            System.out.print("Indtast tal her: ");

            int menuValg = scan.nextInt();

            switch (menuValg) {
                case 1 -> {
                    LaesMenuen.visMenu();
                }
                case 2 -> {
                    // lav bestilling
                    int pizzaValgt = 0;
                    Boolean pickingPossiblePizza = true;
                    while (pickingPossiblePizza) {

                        System.out.print("Vælg pizza: ");
                        pizzaValgt = scan.nextInt();

                        if (pizzaValgt<=0 || pizzaValgt > 30) {
                            System.out.print("Not valid pizza number \n");
                        } else {
                            pickingPossiblePizza = false;
                        }
                    }
                    System.out.print("Hvor lang tid til pickup i minutter?: ");
                    int tidTilPickup = scan.nextInt();

                    Order.makeOrder(pizzaValgt, tidTilPickup);
                }
                case 3 -> {
                    Order.finishOrder();

                }
                case 4 -> {
                    Order.showStatistics();

                }
                case 6969 -> {
                    isRunning = false;
                    System.out.println("Closing Program");
                }
                default -> System.out.println("\n###Invalid input. pick between 1-4###\n");
            }
        }
        scan.close();
    }
}