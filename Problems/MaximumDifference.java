package Problems;

class MaximumDifferenceInArray{
    public void maximumDifference(int arr[]){

        if(arr.length == 0) {
            System.out.println("Empty Array");
            return;
        }
        int largest = Integer.MIN_VALUE;
        int smallest = Integer.MAX_VALUE;

        for(int i = 0; i < arr.length; i++){
            if(arr[i] > largest) {
                largest = arr[i];
            }
            if(arr[i] < smallest) {
                smallest = arr[i];
            }
        }

        System.out.println("MAX Difference = " + (largest-smallest));
    }
}
public class MaximumDifference {
    public static void main(String[] args) {
        MaximumDifferenceInArray m = new MaximumDifferenceInArray();
        int arr[] = {-5, -2, -10, -1};
        m.maximumDifference(arr);
    }
}
