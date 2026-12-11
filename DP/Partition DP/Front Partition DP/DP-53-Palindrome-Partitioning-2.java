import java.util.*;

class Solution {
    public int minCut(String s) {

    }

    private boolean isPalindrome(String s, int startIndex, int endIndex) {
        int index = 0;
        while(startIndex + index != endIndex - index) {
            if(s.charAt(startIndex + index) != s.charAt(endIndex - index)) return false;
            index++;
        }
        return true;
    }
}

class Scratch {
    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(sol.minCut(""));;
    }
}