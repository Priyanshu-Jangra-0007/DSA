class Solution {
    public int maxArea(int[] height) {
        int n=height.length;
        int area=0;
        int low=0;
        int high=n-1;
        while(low<high){
            int width=high-low;
            int h=Math.min(height[low],height[high]);
            area=Math.max(area,width*h);
            if(height[low]<height[high]){
                low++;
            }
            else high--;
        }
        return area;
    }
}