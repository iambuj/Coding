package HashMap;
import java.util.*;

class Majority {
    public int majorityElement(int[] nums) {
        HashMap<Integer , Integer> map = new HashMap<>();


        for(int i = 0; i < nums.length; i++) {
            int x = map.getOrDefault(nums[i] , 0);
            map.put(nums[i] , x + 1);
        }
        int majority = 0;
        for(int key : map.keySet()) {
            if(map.get(key) > nums.length/2) {
                majority = key;
            }
        }
        return majority;
    }
}

public class HashMap12 {
    public static void main(String[] args) {
        Majority mj = new Majority();
        int nums[] = {1,2,3,5,3,4,2,3,3,3,3,3,4,3,3,3};
        System.out.println(mj.majorityElement(nums));
    }
}
