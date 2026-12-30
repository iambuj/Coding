package Problems;

import java.util.ArrayList;
import java.util.HashMap;

class IntersectionBtwnArrays2{
    public int[] intersect(int[] nums1, int[] nums2) {
        HashMap<Integer , Integer> map = new HashMap<>();
        ArrayList<Integer> list = new ArrayList<>();
        for(int i = 0; i < nums1.length; i++) {
            int x = map.getOrDefault(nums1[i] , 0);
            map.put(nums1[i] , x+1);
        }
        for(int i = 0; i < nums2.length; i++) {
            if(map.containsKey(nums2[i])) {
                list.add(nums2[i]);
                map.put(nums2[i] , map.get(nums2[i]) - 1);
                if(map.get(nums2[i]) == 0) {
                    map.remove(nums2[i]);
                }
            }
        }
        int arr3[] = new int[list.size()];
        for(int i = 0; i < list.size(); i++) {
            arr3[i] = list.get(i);
        }
        return arr3;
    }
}
public class IntersectionOfTwoArraysII {
    public static void main(String[] args) {
        IntersectionBtwnArrays2 i = new IntersectionBtwnArrays2();
        int[] nums1 = {1,1,2,2,2};
        int[] nums2 = {1,1,1,2,2};
        System.out.println(java.util.Arrays.toString(i.intersect(nums1, nums2)));
    }
}
