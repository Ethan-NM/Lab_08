import java.util.Scanner;

public class GetUserName {
    static void getFullName(Scanner scanner){
        String fullName = SafeInput.getNonZeroLenString(scanner, "What is your full name");
        System.out.println("Your full name is " + fullName);
    }
}
