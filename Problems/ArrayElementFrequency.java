package Problems;

import java.util.HashMap;

class ArrayFrequency{
    public void elementFrequency(int arr[]) {
        HashMap<Integer , Integer> map = new HashMap<>();

        for(int i = 0; i < arr.length; i++) {
            int x = map.getOrDefault(arr[i], 0);
            map.put(arr[i], x+1);
        }
        for(int key : map.keySet()){
            System.out.println(key + " occurs " + map.get(key) + " times");
        }
    }
}
public class ArrayElementFrequency {
    public static void main(String[] args) {
        ArrayFrequency f = new ArrayFrequency();
        int arr[] = {10, 20, 10, 30, 20, 10, 40, 30};
        f.elementFrequency(arr);
    }
}
