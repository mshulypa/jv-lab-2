package sinCalcultaion;

import java.util.Arrays;

public class CalculateImpl implements Calculate{
    @Override
    public double[] calculateSin(int size) {
        double[] sin = new double[size];
        for (int i = 0; i < size; i++) {
            double x = Math.random();
            sin[i] = Math.sin(x);
        }
        Arrays.sort(sin);
        return sin;
    }
}
