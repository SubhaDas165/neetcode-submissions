class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (o1, o2)->o1[0]-o2[0]);
        ArrayList<int[]> ans= new ArrayList<>();
        int n=intervals.length;
        int start=intervals[0][0];
        int end=intervals[0][1];
        int i=1;
        while(i<n){
            int cr[]=intervals[i];
            int st=cr[0];
            int en=cr[1];
            if(st<=end){
                end=Math.max(en, end);
            }else{
                ans.add(new int []{start, end});
                start=st;
                end=en;
            }
            i++;
        }
        ans.add(new int []{start, end});
        return ans.toArray(new int[0][]);
    }
}
