package semester1.practice08;
import java.util.Arrays;

public class WeatherDay {
    private String date;
    private double[] hourlyTemps;

    public WeatherDay(String date, double[] hourlyTemps) {
        this.date = date;
        this.hourlyTemps = new double[hourlyTemps.length];
        for (int i = 0; i < hourlyTemps.length; i++) {
            this.hourlyTemps[i] = hourlyTemps[i];
        }
    }

    public double getMinTemp() {
        double min = Double.MAX_VALUE;
        for (double t : hourlyTemps) if (t < min) min = t;
        return min;
    }

    public double getMaxTemp() {
        double max = -Double.MAX_VALUE;
        for (double t : hourlyTemps) if (t > max) max = t;
        return max;
    }

    public double getAverageTemp() {
        if (hourlyTemps.length == 0) return 0;
        double sum = 0;
        for (double t : hourlyTemps) sum += t;
        return sum / hourlyTemps.length;
    }

    @Override
    public String toString() {
        return String.format("WeatherDay{date='%s', temps=%s, avg=%.2f°C}",
                date, Arrays.toString(hourlyTemps), getAverageTemp());
    }
}
