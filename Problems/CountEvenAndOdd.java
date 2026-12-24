package Problems;
class CountEvenOdd{
    public void evenOddCount(int arr[]) {
        int odd = 0;
        int even = 0;
        for(int i = 0;i < arr.length; i++) {
            if(arr[i] % 2 == 0){
                even++;
            }
            else{
                odd++;
            }
        }
        System.out.println("Odd = " + odd);
        System.out.println("Even = " + even);
    }
}
public class CountEvenAndOdd {
    public static void main(String[] args) {
        CountEvenOdd c = new CountEvenOdd();
        int arr[] = {1, 2, 3, 4, 5, 6};
        c.evenOddCount(arr);
    }
}
