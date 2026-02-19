import java.util.Scanner;

public class DevTest {
    void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        int maxDay = 0;

        int year = SafeInput.getRangedInt(scanner, "What year were you born", 1950, 2015);
        int month = SafeInput.getRangedInt(scanner, "What month were you born", 1, 12);

        switch (month){
            case 1,3,5,7,8,10,12 -> maxDay = 31;
            case 2 -> maxDay = 29;
            case 4,6,9,11 -> maxDay = 30;
        }

        int day = SafeInput.getRangedInt(scanner, "What day were you born", 1, maxDay);
        int hour = SafeInput.getRangedInt(scanner, "What hour were you born", 1, 24);
        int minute = SafeInput.getRangedInt(scanner, "What minute were you born", 1, 59);

        System.out.println(String.format("You were born %d, %d, %d at %d minute(s), %d hour(s)", month,day,year,minute,hour));

    }
}
