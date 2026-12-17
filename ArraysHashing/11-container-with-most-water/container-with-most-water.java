class Solution {
    public int maxArea(int[] height) {
        int n = height.length;
        int low = 0; int high = n-1;
        int max_area = 0;

        while(low < high){
            int h = Math.min(height[low],height[high]);
            int w = high - low;
            int area = h * w;
            if(area > max_area) max_area = area;
            if(height[low] < height[high]) low++;
            else high--;
        }
        return max_area;
    }
}