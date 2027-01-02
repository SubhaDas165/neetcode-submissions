class Solution {
    public int trap(int[] height) {
        int n=height.length;
        int leftMax[]= new int[n];
        int rightMax[]=new int[n];
        int curMax=height[0];
        for(int i=0;i<n;i++){
            leftMax[i]=Math.max(curMax,height[i] );
            curMax=leftMax[i];
        }
        curMax=height[n-1];
        for(int i=n-1;i>=0;i--){
            rightMax[i]=Math.max(curMax,height[i] );
            curMax=rightMax[i];
        }
        int ans=0;
        for(int i=0;i<n;i++){
            ans+=Math.min(leftMax[i], rightMax[i])-height[i];
        }
        return ans;
    }
}
