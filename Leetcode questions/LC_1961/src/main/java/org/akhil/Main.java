package org.akhil;

public class Main {
    public static void main(String[] args) {
        String s = "iloveleetcode";
        String[] words = new String[]{"i", "love", "leetcode", "apples"};

        Solution solution = new Solution();
        System.out.println(solution.isPrefixString(s, words));
    }
}