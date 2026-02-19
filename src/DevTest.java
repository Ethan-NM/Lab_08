import java.util.Scanner;

public class DevTest {

    void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        double totalCost = CheckOut.checkOut(scanner);
        System.out.println("Your full price at check out is " + totalCost);

    }
}
