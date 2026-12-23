import java.util.*;

//https://www.geeksforgeeks.org/problems/boolean-parenthesization5610/1
class Solution {
    int mod = 1000000000 + 7;

    public int countWays(String s) {
        int[][][] dp = new int[s.length()][s.length()][2];
        for(int[][] grid: dp) {
            for(int[] row: grid) Arrays.fill(row, -1);
        }
        return memoization(s, 0, s.length() - 1, true, dp);
    }

    int memoization(String s, int i, int j, boolean isTrue, int[][][] dp) {
        if(i > j) return 0;
        if(dp[i][j][isTrue ? 1 : 0] != -1) return dp[i][j][isTrue ? 1 : 0];

        if(i == j) {
            if(isTrue) return s.charAt(i) == 'T' ? 1 : 0;
            else return s.charAt(i) == 'F' ? 1 : 0;
        }

        long ways = 0;
        for(int k = i + 1;k <= j - 1;k += 2) {
            long lT = memoization(s, i, k - 1, true, dp) % mod;
            long lF = memoization(s, i, k - 1, false, dp) % mod;

            long rT = memoization(s, k + 1, j, true, dp) % mod;
            long rF = memoization(s, k + 1, j, false, dp) % mod;

            if(s.charAt(k) == '&') {
                if(isTrue) ways = (ways + (lT * rT) % mod) % mod;
                else {
                    long falseWays = ((lF * rF) % mod + (lT * rF) % mod + (lF * rT) % mod) % mod;
                    ways = (ways + falseWays) % mod;
                }
            } else if(s.charAt(k) == '|') {
                if(isTrue) {
                    long trueWays = ((lT * rT) % mod + (lT * rF) % mod + (lF * rT) % mod) % mod;
                    ways = (ways + trueWays) % mod;
                } else {
                    ways = (ways + ((lF * rF) % mod) % mod) % mod;
                }
            } else if(s.charAt(k) == '^') {
                if(isTrue) {
                    ways = (ways + ((lT * rF) % mod + (lF * rT) % mod) % mod) % mod;
                } else {
                    ways = (ways + ((lF * rF) % mod + (lT * rT) % mod) % mod) % mod;
                }
            }
        }
        return dp[i][j][isTrue ? 1 : 0] = (int)ways;
    }
}

class Scratch {
    public static void main(String[] args) {
        Solution sol = new Solution();
        String expression1 = "T|T&F^T";
        String expression2 = "F&T";
        System.out.println(sol.countWays(expression1));
        System.out.println(sol.countWays(expression2));
    }
}