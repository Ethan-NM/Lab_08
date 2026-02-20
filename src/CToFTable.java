public class CToFTable {
    public static double CToF(double c){
        return (c*1.8) + 32;
    }

    public static void makeTable(){
        for(int i = -100; i <= 100; i++){
            double f = CToF(i);
            System.out.printf("%8d | %7.1f\n", i, f);
        }
    }
}
