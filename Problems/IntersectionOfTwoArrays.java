package Problems;

import java.util.ArrayList;
import java.util.HashMap;

class IntersectionofArrays{
    public int[] intersection(int[] nums1, int[] nums2) {
        HashMap<Integer , Integer> map = new HashMap<>();
        for(int  i = 0; i < nums1.length; i++){
            map.put(nums1[i] , i);
        }

        ArrayList<Integer> list = new ArrayList<>();

        for(int i = 0; i < nums2.length; i++) {
            if(map.containsKey(nums2[i]) == true){
                list.add(nums2[i]);
                map.remove(nums2[i]);
            }
        }
        int arr3[] = new int[list.size()];
        for(int i = 0; i < list.size(); i++) {
            arr3[i] = list.get(i);
        }
        return arr3;
    }
}

public class IntersectionOfTwoArrays {
    public static void main(String[] args) {
        IntersectionofArrays i = new IntersectionofArrays();
        int[] nums1 = {1,1,1,2,2};
        int[] nums2 = {1,1,2,2,3};
        System.out.println(java.util.Arrays.toString(i.intersection(nums1, nums2)));
    }
}
