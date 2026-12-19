package Problems;

import java.util.HashMap;

class ElementMajority{
    public void majorityElemnt(int arr[]) {
        HashMap<Integer , Integer> map = new HashMap<>();
        for(int i = 0; i < arr.length; i++) {
            int x = map.getOrDefault(arr[i], 0);
            map.put(arr[i], x+1);

            if(map.get(arr[i]) > arr.length/2) {
                System.out.println(arr[i]);
                return;
            }
        }
        System.out.println("No Majority Element");
    }
}
public class MajorityElement {
    public static void main(String[] args) {
        ElementMajority e = new ElementMajority();
        int arr[] = {3, 3, 4, 2, 3, 3, 3};
        e.majorityElemnt(arr);
    }
}
