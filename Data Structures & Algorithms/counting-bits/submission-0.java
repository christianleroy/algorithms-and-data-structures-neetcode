class Solution {
    public int[] countBits(int n) {
        if(n < 1) {
            return new int[]{0};
        }

        int[] dp = new int[n + 1];
        dp[0] = 0;
        dp[1] = 1;
        int currBit = 2;

        for(int i = 2; i <= n; i++) {
            if(i == currBit * 2) {
                currBit = i;
                dp[i] = 1;
            } else {
                dp[i] = 1 + dp[i - currBit];
            }
        }
        return dp;
    }
}
