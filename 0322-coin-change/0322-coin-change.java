class Solution {
    public int coinChange(int[] coins, int amount) {

        int[] dp = new int[amount + 1];

        // Initialize all amounts as unreachable
        Arrays.fill(dp, amount + 1);

        dp[0] = 0;

        for (int i = 1; i <= amount; i++) {
            for (int coin : coins) {
                if (i - coin >= 0) {
                    dp[i] = Math.min(dp[i], 1 + dp[i - coin]);
                }
            }
        }

        return dp[amount] > amount ? -1 : dp[amount];
        // if(amount == 0){
        //     return 0;
        // }
        // int totalCoins = 0;
        // int totalAmount = 0;
        // Arrays.sort(coins);
        // int idx = coins.length - 1;
        // while(idx >= 0){
        //     if(totalAmount + coins[idx] > amount ){
        //         idx--;
        //     }else if(totalAmount + coins[idx] == amount ){
        //        return totalCoins + 1;
        //     }else{
        //         totalCoins++;
        //         totalAmount += coins[idx];
        //     }
        // }
        // return -1;
    }
}