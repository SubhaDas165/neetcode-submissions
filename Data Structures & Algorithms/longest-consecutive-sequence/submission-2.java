class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums.length==0)return 0;
        int n=nums.length;
        int ans=0;
        Set<Integer> set= new HashSet<>();
        for(int num: nums){
            set.add(num);
        }
        for(int num: set){
            if(!set.contains(num-1)){
                int cur=num;
                int cnt=1;
                while(set.contains(cur+1)){
                    cur++;
                    cnt++;
                }
                ans=Math.max(cnt, ans);
            }
        }

        return ans;
    }
}
