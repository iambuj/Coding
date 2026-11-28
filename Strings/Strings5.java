class ReverseString{
    public String revString(String s) {
        int left = 0;
        int right = s.length()-1;
        StringBuilder sb = new StringBuilder(s);
        for(int i = 0; i < s.length()/2; i++) {
            char temp = s.charAt(left);
            sb.setCharAt(left, sb.charAt(right));
            sb.setCharAt(right, temp);

            left++;
            right--;
        }
        return sb.toString();
    }
}
public class Strings5 {
    public static void main(String[] args) {
        ReverseString rv = new ReverseString();
        String s = "Hello";
        System.out.println(rv.revString(s));
    }
}
