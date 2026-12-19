package org.akhil;

public class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder();
        int i=0;

        while(i<words.length && sb.length() <= s.length()){
            sb.append(words[i]);

            if(s.equals(sb.toString())){
                return true;
            }

            i++;
        }

        return false;
    }
}
