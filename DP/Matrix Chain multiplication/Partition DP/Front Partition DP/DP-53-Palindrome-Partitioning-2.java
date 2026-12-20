import java.util.*;

class Solution {
    public int minCut(String s) {
        return recursion(s, 0, 0);
    }

    private int recursion(String s, int startIndex, int endIndex) {
        if(startIndex == s.length() || endIndex == s.length()) return 1_000_000;

        int pick = 0;
        if(isPalindrome(s, startIndex, endIndex)) {
            pick = 1 + recursion(s, endIndex + 1, endIndex + 1);
            int notPick = recursion(s, startIndex, endIndex + 1);
        }


        return Math.min(pick, notPick);
    }

    private boolean isPalindrome(String s, int startIndex, int endIndex) {
        int index = 0;
        while(startIndex + index <= endIndex - index) {
            if(s.charAt(startIndex + index) != s.charAt(endIndex - index)) return false;
            index++;
        }
        return true;
    }
}

class Scratch {
    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(sol.minCut("aab"));;
    }
}