package org.akhil;

public class Solution {
    public long appealSum(String s) {
        int[] last = new int[26];
        long curr = 0;
        long result = 0;
        for (int i = 0; i < s.length(); i++) {
            int chIndex = s.charAt(i) - 'a';
            curr = curr + (i + 1 - last[chIndex]);
            result = result + curr;
            last[chIndex] = i + 1;
        }
        return result;
    }
}
