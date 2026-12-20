package Problems;

import java.util.ArrayList;

class MoveZerosToEnd{
    public void MoveAllZerosToTheEnd(int arr[]) {
        ArrayList<Integer> list = new ArrayList<>();
        for(int i = 0; i < arr.length; i++) {
            if(arr[i] != 0) {
                list.add(arr[i]);
            }
        }
        for(int i = 0; i < arr.length; i++) {
            if(arr[i] == 0) {
                list.add(arr[i]);
            }
        }
        System.out.println(list);
    }
}
public class MoveAllZeros {
    public static void main(String[] args) {
        MoveZerosToEnd m = new MoveZerosToEnd();
        int arr[] = {0,1,0,3,12};
        m.MoveAllZerosToTheEnd(arr);
    }
}
