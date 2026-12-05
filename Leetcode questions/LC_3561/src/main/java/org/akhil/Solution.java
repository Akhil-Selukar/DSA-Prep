package org.akhil;

public class Solution {
    // Solution 1 - using stack
    // O(N)/O(N)
    // public String resultingString(String s) {
    //     Stack<Character> stack = new Stack<>();

    //     for(int i=0; i<s.length(); i++){
    //         char ch = s.charAt(i);

    //         if(!stack.isEmpty() && (Math.abs(stack.peek() - ch) == 1 || Math.abs(stack.peek() - ch) == 25)){
    //             stack.pop();
    //         } else {
    //             stack.push(ch);
    //         }
    //     }

    //     StringBuilder sb = new StringBuilder();
    //     for(char ch:stack){
    //         sb.append(ch);
    //     }

    //     return sb.toString();
    // }


    // -------------------------
    // Solution 2 - without stack
    // O(N)/O(N)
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder();

        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);

            if(!sb.isEmpty() && (Math.abs(sb.charAt(sb.length()-1) - ch) == 1 || Math.abs(sb.charAt(sb.length()-1) - ch) == 25)){
                sb.deleteCharAt(sb.length()-1);
            } else {
                sb.append(ch);
            }
        }

        return sb.toString();
    }
}
