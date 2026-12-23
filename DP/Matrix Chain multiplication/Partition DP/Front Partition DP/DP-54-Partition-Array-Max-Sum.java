import java.util.*;

//https://leetcode.com/problems/partition-array-for-maximum-sum/description/

class Solution {
    public int maxSumAfterPartitioning(int[] arr, int k) {
        int[] dp = new int[arr.length];
        Arrays.fill(dp, -1);
        return memoization(arr, k, 0, dp);
    }

    int recursion(int[] arr, int n, int i) {
        if(i == arr.length) return 0;

        int maxSum = Integer.MIN_VALUE;
        for(int j = i;j < arr.length;j++) {
            int localMax = Integer.MIN_VALUE;
            for(int k = 0;k < n && j + k < arr.length;k++) {
                localMax = Math.max(arr[j + k], localMax);
                int sum = (k + 1) * localMax + recursion(arr, n, j + k + 1);
                maxSum = Math.max(sum, maxSum);
            }
        }
        return maxSum;
    }

    int memoization(int[] arr, int n, int i, int[] dp) {
        if(i == arr.length) return 0;

        if(dp[i] != -1) return dp[i];

        int maxSum = Integer.MIN_VALUE;
        for(int j = i;j < arr.length;j++) {
            int localMax = Integer.MIN_VALUE;
            for(int k = 0;k < n && j + k < arr.length;k++) {
                localMax = Math.max(arr[j + k], localMax);
                int sum = (k + 1) * localMax + recursion(arr, n, j + k + 1);
                maxSum = Math.max(sum, maxSum);
            }
        }
        return dp[i] = maxSum;
    }

    int tabulation(int[] arr, int n) {
        int[] dp = new int[arr.length];

        for(int i = arr.length - 1;i >= 0;i--) {
            int maxSum = Integer.MIN_VALUE;
            for (int j = i; j < arr.length; j++) {
                int localMax = Integer.MIN_VALUE;
                for (int k = 0; k < n && j + k < arr.length; k++) {
                    localMax = Math.max(arr[j + k], localMax);
                    int sum = (k + 1) * localMax + recursion(arr, n, j + k + 1);
                    maxSum = Math.max(sum, maxSum);
                }
            }
            dp[i] = maxSum;
        }

        return dp[0];
    }
}

class Scratch {
    public static void main(String[] args) {
        Solution sol = new Solution();
        int[] arr = new int[]{1, 4, 1, 5, 7, 3, 6, 1, 9, 9, 3};
        System.out.println(sol.tabulation(arr, 4));
    }
}