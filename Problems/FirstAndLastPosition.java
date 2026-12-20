package Problems;

class FirstAndLastOccurence{
    public int[] firstAndLastPositionOfAnElement(int arr[], int target) {
        int newArr[] = {-1, -1};

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                if (newArr[0] == -1) {
                    newArr[0] = i;
                }
                newArr[1] = i;
            }
        }

        return newArr;
    }
}
public class FirstAndLastPosition {
    public static void main(String[] args) {
        FirstAndLastOccurence f = new FirstAndLastOccurence();
        int arr[] = {1, 2, 3, 4, 5};
        int target = 3;
        System.out.println(java.util.Arrays.toString(f.firstAndLastPositionOfAnElement(arr, target)));
    }
}
