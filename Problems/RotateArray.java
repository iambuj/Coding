package Problems;

class RotateArrayToK{
    public void rotateToK(int arr[] , int k) {
        int left = 0;
        int right = k;
        for(int i = 0 ; i < k/2; i++) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }

        for(int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
public class RotateArray {
    public static void main(String[] args) {
        RotateArrayToK r = new RotateArrayToK();
        int arr[] = {1, 2, 3, 4, 5};
        int k = 2;
        r.rotateToK(arr, k);
    }
}
