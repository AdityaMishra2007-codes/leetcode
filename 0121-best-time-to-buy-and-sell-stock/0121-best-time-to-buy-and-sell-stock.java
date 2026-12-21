class Solution {
    public int maxProfit(int[] prices) {
        int maxprofit=0;
        int c=Integer.MAX_VALUE;
        for(int i =0;i<prices.length;i++){
            if(prices[i]<c){
                c=prices[i];
            }
            if(maxprofit<prices[i]-c){
                maxprofit=prices[i]-c;
            }

        }
        return maxprofit;
    }
}