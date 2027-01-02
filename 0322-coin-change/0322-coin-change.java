class Solution {
    int INF = Integer.MAX_VALUE-1;
    public int paisa(int[] coins, int amount, int n, int[][] dp){
        if(amount == 0) return 0;
        if(n==0) return amount%coins[0]==0 ? amount/coins[0]: INF ;
        if(dp[n][amount] != -1){
            return dp[n][amount];
        }

        int notTake = paisa(coins, amount, n-1, dp);
        int take = INF;

        if(amount >= coins[n]) {
            int subResult = paisa(coins, amount - coins[n], n, dp);

            if(subResult != INF) {
                take = 1 + subResult;
            }
        }

        dp[n][amount] = Math.min(take, notTake);
        return dp[n][amount];
    }
    public int coinChange(int[] coins, int amount) {
        int n = coins.length;
        int[][] dp = new int[n][amount+1];
        for(int[] row : dp){
            Arrays.fill(row, -1);
        }
        // int count = 0;
        // dp[0][0] = 0;
        int ans = paisa(coins, amount, n-1, dp);

        return ans >= INF ? -1:ans;
    }
}