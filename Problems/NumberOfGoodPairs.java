package Problems;

class GoodPairs{
    public int numIdenticalPairs(int[] nums) {
        
        int count = 0;
        for(int i = 0; i < nums.length; i++) {
            for(int j = 1; j < nums.length; j++) {
                if(nums[i] == nums[j] && i < j) {
                    count++;
                }
            }
        }
        return count;
    }
}
public class NumberOfGoodPairs {
    public static void main(String[] args) {
        GoodPairs gd = new GoodPairs();
        int nums[] = {1,2,3,1,1,3};
        System.out.println(gd.numIdenticalPairs(nums));
    }
}
