class Solution {
    public int maxProfit(int[] prices) {
        int p=0;
        int fp=0;
        int m = Integer.MAX_VALUE;
        if(prices.length<=1) return 0;
        else{
            for(int i=0; i<prices.length; i++){
                p=0;
                if(prices[i]<m){
                    m=prices[i];
                }
                p = prices[i]-m;
                if(p>fp){
                    fp=p;
                }
            }
        }
        return fp;
    }
}