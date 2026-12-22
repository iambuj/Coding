package Problems;

import java.util.HashMap;

class DuplicateNumberInArray{
    public int numberDuplicacy(int arr[]) {
        HashMap<Integer , Integer> map = new HashMap<>();

        for(int i = 0; i < arr.length; i++) {
            if(map.containsKey(arr[i])) {
                return arr[i];
            }
            int x = map.getOrDefault(arr[i], 0);
            map.put(arr[i], x+1);
        }
        return 0;
    }
}

public class DuplicatedNumberFind {
    public static void main(String[] args) {
        DuplicateNumberInArray d = new DuplicateNumberInArray();
        int arr[] = {3, 1, 3, 4, 2};
        System.out.println(d.numberDuplicacy(arr));
    }
}

}
