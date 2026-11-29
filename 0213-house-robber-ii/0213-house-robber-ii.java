class Solution {
    static int dp[];
    public int rob(int[] nums) {
        int n=nums.length;
        if(n==1) return nums[0];
        dp=new int[n+1];
        Arrays.fill(dp,-1);
        int first=solve(nums,0,n-2);
        dp=new int[n+1];
        Arrays.fill(dp,-1);
        int second=solve(nums,1,n-1);
        return Math.max(first,second);
    }
    public int solve(int nums[],int st,int n){
        if(n<st) return 0;
        if(dp[n]!=-1) return dp[n];
        int left=solve(nums,st,n-2)+nums[n];
        int right=solve(nums,st,n-1);
        return dp[n]=Math.max(left,right);
    }
}