class Solution {
    static int dp[];
    public int rob(int[] nums) {
        int n=nums.length;
        dp=new int[n+1];
        Arrays.fill(dp,-1);
        return solve(nums,n-1);
    }
    public static int solve(int nums[],int n){
        if(n<0) return 0;
        if(dp[n]!=-1) return dp[n];
        int left=solve(nums,n-2)+nums[n];
        int right=solve(nums,n-1);
        return dp[n]=Math.max(left,right);
    }
}