import java.util.*;

class Solution {
    int mod = 1000000007;

    public int countWays(String s) {
        return recursion(s, 0, s.length() - 1, true);
    }

    int recursion(String s, int i, int j, boolean isTrue) {
        if(i > j) return 0;
        if(i == j) {
            if(isTrue) return s.charAt(i) == 'T' ? 1 : 0;
            else return s.charAt(i) == 'F' ? 1 : 0;
        }

        int ways = 0;
        for(int k = i + 1;k <= j - 1;k++) {
            int lT = recursion(s, i, k - 1, true);
            int lF = recursion(s, i, k - 1, false);

            int rT = recursion(s, k + 1, j, true);
            int rF = recursion(s, k + 1, j, false);

            if(s.charAt(k) == '&') {
                if(isTrue) ways = (ways + (lT * rT) % mod) % mod;
                else ways = (ways + (lF * rF) % mod + (lT * rF) % mod + (lF * rT) % mod) % mod;
            } else if(s.charAt(k) == '|') {
                if(isTrue) {
                    ways = (ways + (lT * rT) % mod + (lT * rF) % mod + (lF * rT) % mod) % mod;
                } else {
                    ways = (ways + (lF * rF) % mod) % mod;
                }
            } else if(s.charAt(k) == '^') {
                if(isTrue) {
                    ways = (ways + (lT * rF) % mod + (lF * rT) % mod) % mod;
                } else {
                    ways = (ways + (lF * rF) % mod + (lT * rT) % mod) % mod;
                }
            }
        }
        return ways;
    }
}

class Scratch {
    public static void main(String[] args) {
        Solution sol = new Solution();
        String expression = "T|T&F^T";
        System.out.println(sol.countWays(expression));
    }
}