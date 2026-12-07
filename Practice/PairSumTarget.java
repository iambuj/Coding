package Practice;

import java.util.HashSet;

class PairSum{
    public void targetPair(int arr[] , int target){
        HashSet<Integer> set = new HashSet<>();

        for(int i = 0; i < arr.length; i++) {
            int required = target - arr[i];
            if(set.contains(required)){
                System.out.println(arr[i] + ", " + required);
            }
            else{
                set.add(arr[i]);
            }
        }
    }
}

public class PairSumTarget {
    public static void main(String[] args) {
        PairSum p = new PairSum();
        // int arr[] = {2, 7, 11, 15, 3, 6};
        // int target = 9;
        int arr[] = {4, 4};
        int target = 8;
        p.targetPair(arr, target);
    }
}