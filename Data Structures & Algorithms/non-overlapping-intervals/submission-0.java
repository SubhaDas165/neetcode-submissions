class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        int ans=0;
        Arrays.sort(intervals, (o1, o2)-> o1[0]-o2[0]);
        int start=intervals[0][0];
        int end=intervals[0][1];
        int i =1;
        int n=intervals.length;
        while(i<n){
            int st=intervals[i][0];
            int en=intervals[i][1];
            if(st>=end){
                end=en;
            }else{
                ans++;
                end=Math.min(end, en);
            }
            i++;
        }
        return ans;
    }
}
