import java.util.Hashtable;

public class Menu {
    public static void visMenu() {
        System.out.println("\n----------------------------------------MENU-----------------------------------------");
        System.out.println("1.  Vesuvio: tomatsauce, ost, skinke og oregano................................57kr.-");
        System.out.println("2.  Amerikaner: tomatsauce, ost, oksefars og oregano...........................53kr.-");
        System.out.println("3.  Cacciatore: tomatsauce, pst, pepperoni og oregano..........................57kr.-");
        System.out.println("4.  Carbona: tomatsauce, ost, kødsauce, spaghetti, cocktailpølser og oregano...63kr.-");
        System.out.println("5.  Dennis: tomatsauce, ost, skinke, pepperoni, cocktailpølser og oregano......65kr.-");
        System.out.println("6.  Bertil: tomatsauce, ost, bacon og oregano..................................57kr.-");
        System.out.println("7.  Silvia: tomatsauce, ost, pepperoni, rød peber, løg, oliven og oregano......61kr.-");
        System.out.println("8.  Victoria: tomatsauce, ost, skinke, ananas, champignon, løg og oregano......61kr.-");
        System.out.println("9.  Toronfo: tomatsauce, ost, skinke, bacon, kebab, chili og oregano...........61kr.-");
        System.out.println("10. Capricciosa: tomatsauce, ost, skinke, champignon og oregano................61kr.-");
        System.out.println("11. Hawai: tomatsauce, ost, skinke, ananas og oregano..........................61kr.-");
        System.out.println("12. Le Blissola: tomatsauce, ost, skinke, rejer og oregano.....................61kr.-");
        System.out.println("13. Venezia: tomatsauce, ost, skinke, ananas og oregano........................61kr.-");
        System.out.println("14. Mafia: tomatsauce, ost, pepperoni, bacon, løg og oregano...................61kr.-");
        System.out.println("-------------------------------------------------------------------------------------\n");
    }

    // Make the menu into a hashtable/dictionary for easier use.
    public static Hashtable<Integer, String> menu = new Hashtable<>();
    static {
        menu.put(1, "Vesuvio");
        menu.put(2, "Amerikaner");
        menu.put(3, "Cacciatore");
        menu.put(4, "Carbona");
        menu.put(5, "Dennis");
        menu.put(6, "Bertil");
        menu.put(7, "Silvia");
        menu.put(8, "Victoria");
        menu.put(9, "Toronfo");
        menu.put(10, "Capricciosa");
        menu.put(11, "Hawai");
        menu.put(12, "Le Blissola");
        menu.put(13, "Venezia");
        menu.put(14, "Mafia");
        menu.put(15, "Italiana");
        menu.put(16, "Milano");
        menu.put(17, "Napoli");
        menu.put(18, "Pep");
        menu.put(19, "Pollo");
        menu.put(20, "Vegetaria");
        menu.put(21, "Apollo");
        menu.put(22, "La luna");
        menu.put(23, "Calzone");
        menu.put(24, "Balkan");
        menu.put(25, "Matador");
        menu.put(26, "Mama mia");
        menu.put(27, "Græsk");
        menu.put(28, "Orientale");
        menu.put(29, "Amore");
        menu.put(30, "Palermo");
    }
}