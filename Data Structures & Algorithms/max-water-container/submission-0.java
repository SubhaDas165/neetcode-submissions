class Solution {
    public int maxArea(int[] heights) {
        int ans=0;
        int st=0;
        int end=heights.length-1;
        while(st<end){
            int minlen=Math.min(heights[st], heights[end]);
            int totalarea=minlen*(end-st);
            ans=Math.max(ans,totalarea );
            if(heights[st]<heights[end]){
                st++;
            }else{
                end--;
            }
        }
        return ans;
    }
}
