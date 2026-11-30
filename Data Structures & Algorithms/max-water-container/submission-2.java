class Solution {
    public int maxArea(int[] heights) {
        int area = 0;
        int left = 0;
        int right = heights.length - 1;

        while(left < right) {
            area = Math.max((right - left) * Math.min(heights[left], heights[right]), area);
            if(heights[right] < heights[left]) {
                right--;
            }
            else left++;
        }

        return area;
    }
}
