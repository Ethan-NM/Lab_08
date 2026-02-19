import java.util.Scanner;

public class CheckOut {
    public static double checkOut(Scanner scanner){
        boolean r = true;

        double totalPrice = 0;

        do{
            totalPrice += SafeInput.getRangedDouble(scanner, "What is the cost of your item", .50, 10);
            scanner.nextLine();
            r = SafeInput.getYNConfirm(scanner, "Do you need to scan another item?");
        }while(r);

        return totalPrice;
    }
}
