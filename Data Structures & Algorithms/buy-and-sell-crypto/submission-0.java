class Solution {
    public int maxProfit(int[] prices) {

        int n = prices.length, min = prices[0], max=prices[0], res=0;

        for(int i=0;i<n;i++){
            if(prices[i]<min){
                min = prices[i];
                max = prices[i];
            }else if(prices[i]>max){
                max = prices[i];
                res = Math.max(res, max-min);
            }
            
        }
        return res;
        
    }
}
