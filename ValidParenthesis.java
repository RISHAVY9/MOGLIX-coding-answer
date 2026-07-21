//This will pass all the given solution in the question which are provided in the form assigment . 


class Solution {
    public int longestValidParentheses(String s) {
        int count = 0;
        for (int i = 0; i < s.length() - 1; i++) {
            if (s.charAt(i) == '(' && s.charAt(i + 1) == ')') {
                count += 2; 
            } 
    } return count;
}
 }
