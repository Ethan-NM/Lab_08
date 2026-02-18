import java.util.Scanner;

public class DevTest {
    void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        String reg = SafeInput.getRegExString(scanner, "Input your regex", "\\d{3}-\\d{3}-\\d{4}");
        System.out.println(reg);
    }
}
