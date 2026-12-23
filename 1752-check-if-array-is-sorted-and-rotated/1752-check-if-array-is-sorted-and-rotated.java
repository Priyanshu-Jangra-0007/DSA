class Solution {
    public boolean check(int[] nums) {
        int n=nums.length;
        int brk=-1;
        for(int i=0;i<n-1;i++){
            if(nums[i]>nums[i+1]) brk=i;
        }
        if(brk==-1) return true;
        for(int i=0;i<brk;i++){
            if(nums[i]>nums[i+1]) return false;
        }
        for(int i=brk+1;i<n-1;i++){
            if(nums[i]>nums[i+1]) return false;
        }
        return nums[n-1]<=nums[0];
    }
}