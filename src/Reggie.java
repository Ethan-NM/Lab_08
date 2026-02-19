import java.util.Scanner;

public class Reggie {
    static void regex(Scanner scanner) {
        String ssn = SafeInput.getRegExString(scanner, "What is your ssn", "^\\d{3}-\\d{2}-\\d{4}$");
        String studentM = SafeInput.getRegExString(scanner, "What is your student id", "^(M|m)\\d{5}$");

    }
}