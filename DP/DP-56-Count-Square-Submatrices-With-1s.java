import java.util.*;

//https://leetcode.com/problems/count-square-submatrices-with-all-ones/description/
class Solution {
    public int countSquares(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int[][] dp = new int[rows][cols];
        int ans = 0;
        for(int i = 0;i < rows;i++) {
            for(int j = 0;j < cols;j++) {
                if((i == 0 || j == 0)) {
                    dp[i][j] = matrix[i][j] == 1 ? 1 : 0;
                }
                else {
                    dp[i][j] = matrix[i][j] == 1 ? Math.min(Math.min(dp[i - 1][j - 1],
                                                        dp[i - 1][j]), dp[i][j - 1]) + 1 : 0;
                }
                ans += dp[i][j];
            }
        }
        return ans;
    }
}

class Scratch {
    public static void main(String[] args) {
        Solution sol = new Solution();
        int[][] matrix = new int[][]{{1, 0, 1}, {1, 1, 0}, {1, 1, 0}};
        System.out.println(sol.countSquares(matrix));;
    }
}