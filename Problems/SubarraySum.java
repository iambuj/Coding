package Problems;


class SubarrayTarget{
    public void targetSum(int arr[] , int target) {
        int count = 0; 
        
        for(int i = 0; i < arr.length; i++) {
            int sum = arr[i];
            if(arr[i] == target) {
                count++;
            }
            for(int j = i+1; j < arr.length; j++) {
                sum += arr[j];
                if(sum == target) {
                    count++;
                }
            }
        }
        System.out.println("Count = " + count);
    }
}
public class SubarraySum {
    public static void main(String[] args) {
        SubarrayTarget s = new SubarrayTarget();
        int[] arr = {1, 1, 1};
        int target = 2;
        s.targetSum(arr, target);
    }
}
