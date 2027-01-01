public class Solution {
    public int MaxArea(int[] height) {
        int left = 0;
        int right = height.Length - 1;
        int maxArea = 0;
        while(left<right){
            int width = right - left;
            int waterHeight = Math.Min(height[left], height[right]);
            int area = width * waterHeight;//out of bound exception saved 
            maxArea = Math.Max(area, maxArea);
            if(height[left]<height[right]){
                left++;
            } else {
                right--;
            }
        }
        return maxArea;
    }
}