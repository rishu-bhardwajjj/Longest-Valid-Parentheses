import java.util.Scanner;

class Solution {
    public static int longestValidParentheses(String s) {

        int open = 0;
        int close = 0;
        int answer = 0;

        // Traverse from left to right
        for (int i = 0; i < s.length(); i++) {

            if (s.charAt(i) == '(') {
                open++;
            } else {
                close++;
            }

            if (open == close) {
                answer = Math.max(answer, open + close);
            } else if (close > open) {
                open = 0;
                close = 0;
            }
        }

        // Reset counters for reverse traversal
        open = 0;
        close = 0;

        // Traverse from right to left
        for (int i = s.length() - 1; i >= 0; i--) {

            if (s.charAt(i) == '(') {
                open++;
            } else {
                close++;
            }

            if (open == close) {
                answer = Math.max(answer, open + close);
            } else if (open > close) {
                open = 0;
                close = 0;
            }
        }

        return answer;
    }
      public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s = sc.next();

        int result = longestValidParentheses(s);

        System.out.println("Longest valid parentheses length: " + result);
    }
}
