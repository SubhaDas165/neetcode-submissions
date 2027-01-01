class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int i=0;
        int n=numbers.length-1;
        while(i<=n){
            int n1=numbers[i];
            int n2=numbers[n];
            int sum=n1+n2;
            if(sum==target){
                return new int[]{i+1, n+1};
            }else if(sum>target){
                n--;
            }else{
                i++;
            }
        }
        return new int[0];
    }
}
