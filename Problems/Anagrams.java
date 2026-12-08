
package Problems;

class Anagram {
    public void checkAnagram(String s1, String s2) {

        if (s1.length() != s2.length()) {
            System.out.println("The strings are not Anagrams");
            return;
        }

        StringBuilder sb = new StringBuilder(s2);

        for (int i = 0; i < s1.length(); i++) {
            char ch = s1.charAt(i);
            int index = -1;

            for (int j = 0; j < sb.length(); j++) {
                if (ch == sb.charAt(j)) {
                    index = j;
                    break;
                }
            }

            if (index == -1) {
                System.out.println("The strings are not Anagrams");
                return;
            }

            sb.deleteCharAt(index);
        }

        System.out.println("The strings are Anagrams");
    }
}

public class Anagrams {
    public static void main(String[] args) {
        Anagram a = new Anagram();

        String s1 = "listen";
        String s2 = "silent";

        a.checkAnagram(s1, s2);
    }
}
