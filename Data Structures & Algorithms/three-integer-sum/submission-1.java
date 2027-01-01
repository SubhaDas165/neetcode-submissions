class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        //[-1,0,1,2,-1,-4]
        List<List<Integer>> ans= new ArrayList<>();
        Arrays.sort(nums);
        int n=nums.length;
        for(int i=0;i<n;i++){
            if (i > 0 && nums[i] == nums[i - 1]) continue;
            int a1=nums[i];
            int st=i+1;
            int end=n-1;
            while(st<end){
                int a2=nums[st];
                int a3=nums[end];
                int sum=a1+a2+a3;
                if(sum==0){
                    List<Integer> sum0= new ArrayList<>();
                    sum0.add(a1);
                    sum0.add(a2);
                    sum0.add(a3);
                    ans.add(sum0);
                    st++;
                    // end--;
                    while (st < end && nums[st] == nums[st - 1]) st++;
                    // while (st < end && nums[end] == nums[end + 1]) end--;
                }else if(sum<0){
                    st++;
                }else{
                    end--;
                }
            }
        }
        return ans;
    }
}
