import java.util.Arrays;
import sinCalcultaion.Calculate;
import sinCalcultaion.CalculateImpl;

public class Main {
    public static void main(String[] args) {
        int size = 10;
        Calculate calculate = new CalculateImpl();
        System.out.println(Arrays.toString(calculate.calculateSin(size)));
    }
}