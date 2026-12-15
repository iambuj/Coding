package Problems;

class Temprture {
    public void convertTemperature(double celsius) {
        double kelvin = celsius + 273.15;
        double fahrenheit = celsius * 1.80 + 32.00;

        double[] ans = new double[2];
        ans[0] = kelvin;
        ans[1] = fahrenheit;

        System.out.println(java.util.Arrays.toString(ans));
    }
}

public class ConvertTemprature {
    public static void main(String[] args) {
        Temprture t = new Temprture();
        double celsius = 36.50;
        t.convertTemperature(celsius);
    }
}
