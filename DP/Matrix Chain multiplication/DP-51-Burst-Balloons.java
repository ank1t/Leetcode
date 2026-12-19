import java.util.*;

class Solution {
    public int maxCoins(int[] nums) {
        int n = nums.length;
        int[] coins = new int[n + 2];
        coins[0] = 1;
        coins[coins.length - 1] = 1;

        for(int k = 0;k < nums.length;k++) {
            coins[k + 1] = nums[k];
        }
        int[][] dp = new int[nums.length + 2][nums.length + 2];
        for(int[] row: dp) Arrays.fill(row, -1);
        return memoization(coins, 1, nums.length, dp);
    }

    int recursion(int[] nums, int i, int j) {
        if(i > j) return 0;

        int max = Integer.MIN_VALUE;
        for(int k = i;k <= j;k++) {
            int coins = nums[i - 1] * nums[k] * nums[j + 1];
            coins += recursion(nums, i, k - 1) + recursion(nums, k + 1, j);
            max = Math.max(coins, max);
        }
        return max;
    }

    int memoization(int[] nums, int i, int j, int[][] dp) {
        if(i > j) return 0;

        if(dp[i][j] != -1) return dp[i][j];

        int max = Integer.MIN_VALUE;
        for(int k = i;k <= j;k++) {
            int coins = nums[i - 1] * nums[k] * nums[j + 1];
            coins += recursion(nums, i, k - 1) + recursion(nums, k + 1, j);
            max = Math.max(coins, max);
        }
        return dp[i][j] = max;
    }

    int tabulation(int[] nums) {

    }
}

class Scratch {
    public static void main(String[] args) {
        Solution sol = new Solution();
        int[] nums = new int[]{3, 1, 5, 8};
        System.out.println(sol.maxCoins(nums));
    }
}