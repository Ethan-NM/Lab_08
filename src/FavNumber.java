import java.util.Scanner;

public class FavNumber {
    static void getFavNum(Scanner scanner){
        int favInt = SafeInput.getInt(scanner, "What is your favorite int");
        double favDouble = SafeInput.getDouble(scanner, "What is your favorite double");

        System.out.println("Your favorite int is " + favInt + " and your favorite double is " + favDouble);
    }
}
