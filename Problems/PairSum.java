package Problems;

class Target{
    public void pairSum(int arr[] , int target) {
        for(int i = 0; i < arr.length-1; i++){
            for(int j = i+1; j < arr.length; j++){
                if(arr[i] + arr[j] == target){
                    System.out.println(arr[i] + ", " + arr[j]);
                }
            }
        }
    }
}
public class PairSum {
    public static void main(String[] args) {
        Target t = new Target();
        int arr[] = {2, 7, 11, 15, 3, 6};
        int target = 9;
        t.pairSum(arr, target);
    }
}
