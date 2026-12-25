package Problems;

import java.util.Arrays;

class CheckValidAnagram{
    public boolean validAnagram(String s , String t){
         char arr1[] = s.toCharArray();
        char arr2[] = t.toCharArray();
        if(arr1.length != arr2.length){
            return false;
        }
        Arrays.sort(arr1);
        Arrays.sort(arr2);
        for(int i = 0; i < arr1.length; i++){
            if(arr1[i] != arr2[i]) {
                return false;
            }
        }
        return true;
    }
}
public class ValidAnagram {
    public static void main(String[] args) {
        CheckValidAnagram c = new CheckValidAnagram();
        String s = "aab";
        String t = "abb";
        System.out.println(c.validAnagram(s, t));
    }
}
