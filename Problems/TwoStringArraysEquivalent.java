package Problems;

class StringArraysEquivalent{
    public boolean arrayStringsAreEqual(String[] word1, String[] word2) {
        String a = "";
        String b = "";
        for(String word : word1) {
            a += word;
        }
        for(String word : word2) {
            b += word;
        }
        return a.equals(b);
    }
}
public class TwoStringArraysEquivalent {
    public static void main(String[] args) {
        StringArraysEquivalent s = new StringArraysEquivalent();
        String word1[] = {"abc", "d", "defg"};
        String word2[] = {"abcddefg"};
        System.out.println(s.arrayStringsAreEqual(word1, word2));
    }
}