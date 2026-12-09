
package Problems;

import java.util.HashMap;

class NonRepeating {
    public void firstNonRepeating(String str) {

        HashMap<Character, Integer> map = new HashMap<>();

        // Count character frequencies
        for (int i = 0; i < str.length(); i++) {
            int x = map.getOrDefault(str.charAt(i), 0);
            map.put(str.charAt(i), x + 1);
        }

        // Check characters in original string order
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (map.get(ch) == 1) {
                System.out.println("First Non-Repeating Character: " + ch);
                return;
            }
        }

        System.out.println("No Non-Repeating Character Found");
    }
}

public class FirstNonRepeatingChar {
    public static void main(String[] args) {
        NonRepeating n = new NonRepeating();

        String str = "aabbcde";
        n.firstNonRepeating(str);
    }
}
