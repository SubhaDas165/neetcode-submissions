class Solution {
    public int trap(int[] height) {
        int end=height.length-1;
       int leftMax=0;
       int rightMax=0;
       int ans=0;
       int st=0;
       while(st<=end){
        if(height[st]<height[end]){
            if(height[st]>=leftMax){
                leftMax=height[st];
            }else{
                ans+= leftMax-height[st];
            }
            st++;
        }else{
            if(height[end]>=rightMax){
                rightMax=height[end];
            }else{
                ans+= rightMax-height[end];
            }
            end--;
        }
       }
       return ans;
    }
}
