package org.akhil;

public class Solution {
    // O(N)/O(N)
    public String replaceDigits(String s) {
        int n = s.length();

        char[] chars = s.toCharArray();

        for(int i=1; i<n; i=i+2){
            chars[i] = (char)(chars[i-1] + (chars[i] - '0'));
        }

        return new String(chars);
    }
}
