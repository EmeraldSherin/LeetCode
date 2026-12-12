class Solution {
    public int maxArea(int[] height) {
        int n=height.length;
        int max=0;
        int l=0;
        int r=n-1;
        while(l<r){
            int area=Math.min(height[l],height[r])*(r-l);
            if(height[l]<height[r])l++;
            else r--;
            max=Math.max(area,max);
        }
        return max;
    }
}