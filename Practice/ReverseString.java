package Practice;

class Reverse{
    public int[] stringReverse(int s[]){
        int left = 0;
        int right = s.length-1;
        for(int i = 0; i < s.length/2; i++)  {
            int temp = s[left];
            s[left] = s[right];
            s[right] = temp;

            right--;
            left++;
        }
        return s;
    }
}
public class ReverseString {
    public static void main(String[] args) {
        Reverse r = new Reverse();
        int s[] = {1,2,3,4,5,6,7,8,9,10};
        System.out.println(java.util.Arrays.toString(r.stringReverse(s)));
    }
}
