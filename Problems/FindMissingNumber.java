package Problems;

class MissingNumberr{
    public int missingNumber(int[] nums) {
        int sum1 = 0;
        int sum2 = 0;
        for(int i = 0; i < nums.length; i++) {
            sum1 += nums[i];
        }
        int n = nums.length+1;
        for(int i = 0; i < n; i++){
            sum2 += i;
        }
        int missingNumber = sum2 - sum1;
        return missingNumber;
    }
}
public class FindMissingNumber {
    public static void main(String[] args) {
        MissingNumberr m = new MissingNumberr();
        int nums[] = {3,0,1};
        System.out.println(m.missingNumber(nums));
    }
}
