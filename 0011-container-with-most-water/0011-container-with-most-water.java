class Solution {
    public int maxArea(int[] height) {
        int left = 0;
        int right = height.length - 1;
        int maxArea = 0;
        while(left < right){
            int area = Math.min(height[left],height[right]) * (right - left); //The formula for the area is length * breadth and we are finding the minimum because the water can be strored only upto the smaller height
            maxArea = Math.max(area,maxArea);
            if(height[left] < height[right]){
                left++;
            }else{
                right--;
            }
        }
        return maxArea;
    }
}