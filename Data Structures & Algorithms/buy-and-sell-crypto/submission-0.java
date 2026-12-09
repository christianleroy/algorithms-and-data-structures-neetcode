class Solution {
    public int maxProfit(int[] prices) {
        if(prices.length < 2) {
            return 0;
        }

        int low = prices[0];
        int high = Integer.MIN_VALUE;
        int best = 0;


        for(int i = 1; i < prices.length; i++) {
            if(prices[i] > low) {
                high = prices[i];
                if((high - low) > best) {
                    best = high - low;
                }
            } else if(prices[i] < low) {
                low = prices[i];
            }
        }

        return best;
        
    }
}
