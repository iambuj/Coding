package Problems;

class SumTarget{
    public int[] TwoSum(int arr[] , int target) {
        int left = 0; int right  = arr.length-1;
        while(left < right) {
            int sum = arr[left] + arr[right];
            if(sum == target) {
                return new int[] {left , right};
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }
        return new int[] {-1,-1};
    }
}
public class TwoSumTarget {
    public static void main(String[] args) {
        SumTarget s = new SumTarget();
        int arr[] = {1, 3, 5, 7};
        int target = 10;
        System.out.println(java.util.Arrays.toString(s.TwoSum(arr, target)));
    }
}
