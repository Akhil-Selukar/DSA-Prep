package org.akhil;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Solution {
    // O(K + MN)/O(K) where N is length of s and M is length of sub and K is length of mappings
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        Map<Character, Set<Character>> map = new HashMap<>();

        for (char[] mapping : mappings) {
            Set<Character> set = map.getOrDefault(mapping[0], new HashSet<>());
            set.add(mapping[1]);
            map.put(mapping[0], set);
        }

        int n = s.length();
        int m = sub.length();

        for (int i = 0; i <= n - m; i++) {
            boolean matched = true;
            for (int j = 0; j < m; j++) {
                char sChar = s.charAt(i + j);
                char subChar = sub.charAt(j);
                if (sChar == subChar || (map.containsKey(subChar) && map.get(subChar).contains(sChar))) {
                    continue;
                } else {
                    matched = false;
                    break;
                }
            }
            if (matched) {
                return true;
            }
        }
        return false;
    }
}
