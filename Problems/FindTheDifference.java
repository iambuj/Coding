package Problems;

class CharDiffrence{
    public char findTheDifference(String s, String t){
        int sum = 0;
        int sum2 = 0;
        for(int i = 0; i < s.length(); i++){
            sum  += s.charAt(i);
        }
        for(int i = 0; i < t.length(); i++){
            sum2 += t.charAt(i); 
        }
        int result = (sum2 - sum);
        char x = (char)result;
        return x;
    }
}
public class FindTheDifference {
    public static void main(String[] args) {
        CharDiffrence ch = new CharDiffrence();
        String s = "aabb";
        String t = "ababa";
        System.out.println(ch.findTheDifference(s, t));
    }
}
