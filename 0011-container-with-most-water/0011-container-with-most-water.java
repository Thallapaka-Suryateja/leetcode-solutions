class Solution {
    public int maxArea(int[] height) {
        int i=0,j=height.length-1;
        int maxArea = (Math.min(height[i],height[j])*(j-i));
        while(i<=j){
            maxArea = Math.max(maxArea,(Math.min(height[i],height[j])*(j-i)));
            if(height[i]<height[j]){
                i++;
            }
            else{
                j--;
            }
        }
        return maxArea;
    }
}