
package Problems;

import java.util.HashMap;

class LongestSubstringWithoutRepeating {

    public int subStringWithoutRepeatingCharacters(String s) {

        HashMap<Character, Integer> map = new HashMap<>();

        int left = 0;
        int maxLength = 0;

        for (int right = 0; right < s.length(); right++) {

            char ch = s.charAt(right);

            if (map.containsKey(ch) && map.get(ch) >= left) {
                left = map.get(ch) + 1;
            }

            map.put(ch, right);

            int currentLength = right - left + 1;

            maxLength = Math.max(maxLength, currentLength);
        }

        return maxLength;
    }
}

public class LongestSubstring {

    public static void main(String[] args) {

        LongestSubstringWithoutRepeating l =
                new LongestSubstringWithoutRepeating();

        String s = "pwwkew";

        System.out.println(
            l.subStringWithoutRepeatingCharacters(s)
        );
    }
}
