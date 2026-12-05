package Problems;

class SecondHighest{
    public void secondlargestElement(int arr[]) {
        int largest = arr[0];

        for(int i = 1; i < arr.length; i++) {
            if(largest < arr[i]) {
                largest = arr[i];
            }
        }
        int secondlargest = Integer.MIN_VALUE;
        for(int i = 0; i < arr.length; i++) {
            if(secondlargest < arr[i] && arr[i] < largest){
                secondlargest = arr[i];
            }
        }
        System.out.println("Largest Element = " + largest);
        System.out.println("Second Largest Element = " + secondlargest);
    }
}
public class SecondLargestElement {
    public static void main(String[] args) {
        // int arr[] = {12, 35, 1, 10, 34, 1, 35, 28};
        // int arr[] = {35, 12, 10, 34, 28};
        int arr[] = {-5, -10, -2, -8};
        SecondHighest sh = new SecondHighest();
        sh.secondlargestElement(arr);
    }
}
