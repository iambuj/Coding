package Problems;

class MaximumSubarraySum{
    public void maximumSubarraySum(int arr[]){
        int currentSum = 0;
        int maxsum = Integer.MIN_VALUE;
        for(int i = 0; i < arr.length; i++) {
            currentSum += arr[i];
            if(currentSum > maxsum) {
                maxsum = currentSum;
            }
            if(currentSum < 0) {
                currentSum = 0;
            }
        }
        System.out.println(maxsum);
    }
}
public class MaximumSubarray {
    public static void main(String[] args) {
        MaximumSubarraySum m = new MaximumSubarraySum();
        int arr[] = {5, 4, -1, 7, 8};
        m.maximumSubarraySum(arr);
    }
}
