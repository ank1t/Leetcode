class Solution {
    public int maxSumAfterPartitioning(int[] arr, int k) {
        return recursion(arr, k, 0);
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
}

class Scratch {
    public static void main(String[] args) {
        Solution sol = new Solution();
        int[] arr = new int[]{1, 4, 1, 5, 7, 3, 6, 1, 9, 9, 3};
        System.out.println(sol.maxSumAfterPartitioning(arr, 4));
    }
}