package Problems;

import java.util.HashMap;

class FirstUniqueCharacter{
    public int firstUniqChar(String s) {
        HashMap<Character, Integer> map = new HashMap<>();

        for(int i = 0; i < s.length(); i++) {
            int x = map.getOrDefault(s.charAt(i), 0);
            map.put(s.charAt(i), x + 1);
        }

        for(int i = 0; i < s.length(); i++) {
            if(map.get(s.charAt(i)) == 1) {
                return i;
            }
        }
        return -1;
    }
}

public class FIrstUniqueCharacterInString {
    public static void main(String[] args) {
        FirstUniqueCharacter f = new FirstUniqueCharacter();
        String s = "loveleetcode";
        System.out.println(f.firstUniqChar(s));
    }
}
