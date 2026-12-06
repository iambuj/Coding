package Problems;

import java.util.LinkedHashSet;

class UniqueElements{
    public void removeDuplicates(int arr[]) {
        LinkedHashSet<Integer> set = new LinkedHashSet<>();
        for(int i = 0; i < arr.length; i++){
            set.add(arr[i]);
        }
        for(int key : set){
            System.out.print(key + " ");
        }
    }
}
public class RemoveDuplicates {
    public static void main(String[] args) {
        int arr[] = {10, 20, 10, 30, 20, 40, 30, 50};
        UniqueElements u = new UniqueElements();
        u.removeDuplicates(arr);
    }
}
