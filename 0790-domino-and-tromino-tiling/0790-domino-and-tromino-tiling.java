class Solution {

    public int numTilings(int n) {
        if( n == 1 || n == 2){
            return n;
        }
        int[] dp = new int[n+1];
        dp[0] = 1;
        dp[1] = 1;
        dp[2] = 2;
        int MOD = 1_000_000_007;
        for(int i = 3; i < n+1; i++){
            // dp[i] = 2*dp[i-1] + dp[i-3];
            dp[i] = (int)((2L * dp[i - 1] + dp[i - 3]) % MOD);
        }
        return dp[n];
    }
}