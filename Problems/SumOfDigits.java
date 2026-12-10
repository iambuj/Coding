package Problems;

class DigitsSum{
    public void digitSum(int number) {
        int sum = 0;
        while(number > 0) {
            sum += number % 10;
            number = number / 10;
        }
        System.out.println("Sum Of Digits : " + sum);
    }
}
public class SumOfDigits {
    public static void main(String[] args) {
        DigitsSum d = new DigitsSum();
        int number = 4052;
        d.digitSum(number);
    }
}