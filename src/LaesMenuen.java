import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class LaesMenuen
{

    public static void visMenu() throws FileNotFoundException {
        File menuen = new File("./MariosMenu.txt");
        Scanner scanMenuen = new Scanner(menuen);
        while(scanMenuen.hasNextLine()) {
            System.out.println(scanMenuen.nextLine());
        }
    }
}
