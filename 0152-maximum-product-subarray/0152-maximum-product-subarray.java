class Solution {
    public int maxProduct(int[] nums) {
        int maxprod=nums[0];
        int currmax=1;
        int currmin=1;
        int n=nums.length;
        for(int i=0;i<n;i++){
            if(nums[i]<0){
                int temp=currmax;
                currmax=currmin;
                currmin=temp;
            }
            currmax=Math.max(currmax*nums[i],nums[i]);
            currmin=Math.min(currmin*nums[i],nums[i]);
            maxprod=Math.max(currmax,maxprod);
        }
        return maxprod;
    }
}