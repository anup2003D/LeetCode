class Solution {
    int low = Integer.MAX_VALUE;
    int best=0;
    public int maxProfit(int[] prices) {
        for(int i=0; i<prices.length; i++){
            best=Math.max(best, prices[i]-low);
            low=Math.min(low, prices[i]);
        }   
        return best;
    }
}