class Solution {
    public int jump(int[] nums) {
        int ans=0;
        int reach=0;
        int currend=0;
        int n=nums.length;
        for(int i=0;i<n-1;i++){
            reach=Math.max(reach, nums[i]+i);
            if(currend==i){
                ans++;
                currend=reach;
                if(currend>=n-1){
                    break;
                }
            }
        }
        return ans;
    }
}
