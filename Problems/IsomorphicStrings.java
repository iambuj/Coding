package Problems;

import java.util.HashMap;
class CheckIsomorphicStrings{
    public boolean isIsomorphic(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        
        HashMap<Character, Integer> map1 = new HashMap<>();
        HashMap<Character, Integer> map2 = new HashMap<>();
        
        for (int i = 0; i < s.length(); i++) {
            char c1 = s.charAt(i);
            char c2 = t.charAt(i);
            
            // Dono ka last seen index alag hai toh false
            if (!map1.getOrDefault(c1, 0).equals(map2.getOrDefault(c2, 0))) {
                return false;
            }
            
            map1.put(c1, i + 1);
            map2.put(c2, i + 1);
        }
        
        return true;
    }
}
public class IsomorphicStrings {
    public static void main(String[] args) {
        CheckIsomorphicStrings c = new CheckIsomorphicStrings();
        String s = "bdd";
        String t = "add";
        System.out.println(c.isIsomorphic(s, t));
    }
}
