class Solution {
    public int maxProfit(int[] prices) {
        int n=prices.length;
        int ans=0;
        int i=0;
        int j=1;
        while(i<n && j<n){
            int profit =prices[j]-prices[i];
            if(profit<0){ 
                profit=0;
                i++;
            }
            else{
                ans=Math.max(ans,profit);
                j++;
            }
        }
        return ans;
    }
}