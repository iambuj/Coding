package Problems;

import java.util.HashMap;

class MakeRansomNote{
    public boolean canConstruct(String ransomNote, String magazine) {
        HashMap<Character , Integer> map = new HashMap<>();
        for(int i = 0 ; i < magazine.length(); i++) {
            int x = map.getOrDefault(magazine.charAt(i) , 0);
            map.put(magazine.charAt(i) , x+1);
        }

        for(int i = 0; i < ransomNote.length(); i++) {
            char ch = ransomNote.charAt(i);
            if(!map.containsKey(ch) || map.get(ch) == 0) {
                return false;
            }
            map.put(ch , map.get(ch) - 1);
        }

        return true;
    }
}

public class RansomNote {
    public static void main(String[] args) {
        MakeRansomNote r = new MakeRansomNote();
        String ransomNote = "aabb";
        String magazine   = "ab";

        System.out.println(r.canConstruct(ransomNote, magazine));
    }
}
