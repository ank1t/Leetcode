import java.util.*;

class Solution {
    public int minCost(int n, int[] cuts) {
        if(cuts.length == 1) return n;

        Arrays.sort(cuts);
        int[] arr = new int[cuts.length + 2];

        for(int k = 0;k < arr.length;k++) {
            if(k == 0) arr[k] = 0;
            else if(k == arr.length - 1) arr[k] = n;
            else arr[k] = cuts[k - 1];
        }
        int[][] dp = new int[cuts.length + 2][cuts.length + 2];
        for(int[] row: dp) Arrays.fill(row, -1);

        return memoization(arr, 1, arr.length - 2, dp);
    }
    
    int recursion(int[] cuts, int startIndex, int endIndex) {
        if(startIndex > endIndex) return 0;

        int min = Integer.MAX_VALUE;
        for(int i = startIndex;i <= endIndex;i++) {
            int cost = cuts[endIndex + 1] - cuts[startIndex - 1] +
                    recursion(cuts, i + 1, endIndex) +
                    recursion(cuts, startIndex, i - 1);

            min = Math.min(min, cost);
        }
        return min;
    }

    int memoization(int[] cuts, int startIndex, int endIndex, int[][] dp) {
        if(startIndex > endIndex) return 0;

        if(dp[startIndex][endIndex] != -1) return dp[startIndex][endIndex];
        int min = Integer.MAX_VALUE;

        for(int i = startIndex;i <= endIndex;i++) {
            int cost = cuts[endIndex + 1] - cuts[startIndex - 1] +
                        memoization(cuts, i + 1, endIndex, dp) +
                        memoization(cuts, startIndex, i - 1, dp);

            min = Math.min(cost, min);
        }

        return dp[startIndex][endIndex] = min;
    }

    int tabulation(int[] cuts) {

    }
}

class Scratch {
    public static void main(String[] args) {
        Solution sol = new Solution();
        int n = 7;
        int[] cuts = new int[]{1, 3, 4, 5};
        System.out.println(sol.minCost(n, cuts));
    }
}