/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public boolean canAttendMeetings(List<Interval> intervals) {
        if (intervals == null || intervals.size() <= 1) {
            return true;
        }
        intervals.sort(Comparator.comparingInt(i->i.start));
        List<Interval> finalList= new ArrayList<>();
        int n=intervals.size();
        for(int i=1;i<n;i++){
            if(intervals.get(i).start<intervals.get(i-1).end){
                return false;
            }
        }
        return true;
    }
}
