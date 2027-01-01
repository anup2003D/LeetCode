class Solution {
    public boolean f(int ind, int target, int[] a, int[][] dp){
        if(target==0) return true;
        if(ind==0) return (a[0]==target);
        if(dp[ind][target] != -1) return (dp[ind][target]>0);
        

        boolean notTake = f(ind-1, target, a, dp);
        boolean take = false;

        if(target>=a[ind]){
            take = f(ind-1, target-a[ind], a, dp);
        }

        dp[ind][target] = (take || notTake) ? 1 : 0;
        return dp[ind][target] == 1;
    }
    public boolean canPartition(int[] nums) {
        int n = nums.length;
        int sum = 0;
        for(int i: nums){
            sum+=i;
        }
        
        if(sum%2!=0) return false;

        int k = sum/2;

        int[][] dp = new int[n][k+1];
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }
        return f(n-1, k, nums, dp);
    }
}
