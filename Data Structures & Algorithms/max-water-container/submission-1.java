class Solution {
    public int maxArea(int[] heights) {
        int ans=0;
        int st=0;
        int end=heights.length-1;
        while(st<end){
            int minlen=Math.min(heights[st], heights[end]);
            int totalarea=minlen*(end-st);
            ans=Math.max(ans,totalarea );
            while(st<end && heights[st]<=minlen){
                st++;
            }
            while(st<end && heights[end]<=minlen){
                end--;
            }
        }
        return ans;
    }
}
