package Problems;

class MaximumSubarraySum{
    public void maximumSubarraySum(int arr[]){
        int sum = 0;
        int highest = Integer.MIN_VALUE;
        for(int i = 0; i < arr.length; i++) {
            for(int j = i; j < arr.length; j++) {
                sum += arr[j];
                if(sum > highest) {
                    highest = sum;
                }
            }
            sum = 0;
        }
        System.out.println(highest);
    }
}
public class MaximumSubarray {
    public static void main(String[] args) {
        MaximumSubarraySum m = new MaximumSubarraySum();
        int arr[] = {5, 4, -1, 7, 8};
        m.maximumSubarraySum(arr);
    }
}
