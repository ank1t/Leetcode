import java.util.*;

//https://leetcode.com/problems/palindrome-partitioning-ii/description/
class Solution {
    public int minCut(String s) {
        int[] dp = new int[s.length()];
        Arrays.fill(dp, -1);
        return memoization(s, 0, dp);
    }

    private int recursion(String s, int i) {
        if(i == s.length()) return 0;

        int minCuts = Integer.MAX_VALUE;
        for(int k = i;k < s.length();k++) {
            if(isPalindrome(s, i, k)) {
                int cuts = 1 + recursion(s, k + 1);
                minCuts = Math.min(minCuts, cuts);
            }
        }
        return minCuts;
    }

    private int memoization(String s, int i, int[] dp) {
        if(i == s.length()) return 0;

        if(dp[i] != -1) return dp[i];

        int minCuts = Integer.MAX_VALUE;
        for(int k = i;k < s.length();k++) {
            if(isPalindrome(s, i, k)) {
                int cuts = 1 + memoization(s, k + 1, dp);
                minCuts = Math.min(minCuts, cuts);
            }
        }
        return dp[i] = minCuts;
    }

    int tabulation(String s) {
        int[] dp = new int[s.length() + 1];

        for(int i = s.length() - 1;i >= 0 ;i--) {
            int minCuts = Integer.MAX_VALUE;
            for (int k = i; k < s.length(); k++) {
                if (isPalindrome(s, i, k)) {
                    int cuts = 1 + dp[k + 1];
                    minCuts = Math.min(minCuts, cuts);
                }
            }
            dp[i] = minCuts;
        }
        return dp[0];
    }

    private boolean isPalindrome(String s, int i, int j) {
        int index = 0;
        while(i + index <= j - index) {
            if(s.charAt(i + index) != s.charAt(j - index)) return false;
            index++;
        }
        return true;
    }
}

class Scratch {
    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(sol.tabulation("bababcbadcede") - 1);;
    }
}