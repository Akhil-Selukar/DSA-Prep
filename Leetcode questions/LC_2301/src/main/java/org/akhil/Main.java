package org.akhil;

public class Main {
    public static void main(String[] args) {
        String s = "fool3e7bar";
        String sub = "leet";
        char[][] mappings = new char[][]{{'e', '3'}, {'t', '7'}, {'t', '8'}};

        Solution solution = new Solution();
        System.out.println(solution.matchReplacement(s, sub, mappings));
    }
}