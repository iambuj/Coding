class RevArray{
    public int[] revArray(int arr[]) {
        int left = 0;
        int right = arr.length - 1;

        for(int i = 0; i < arr.length/2; i++) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }
        return arr;
    }
}

public class ReverseArray {
    public static void main(String[] args) {
        RevArray rv = new RevArray();
        int arr[] = {1,2,3,4,5,6,7,8,9,10};
        System.out.println(java.util.Arrays.toString(rv.revArray(arr)));
    }
}
