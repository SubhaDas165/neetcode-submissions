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
        int start=intervals.get(0).start;
        int end=intervals.get(0).end;
        int i=1;
        while(i<n){
            int st=intervals.get(i).start;
            int en=intervals.get(i).end;
            if(st<end){
                end=Math.max(en, end);
            }else{
                finalList.add(new Interval(start, end));
                start=st;
                end=en;
            }
            i++;
        }
        finalList.add(new Interval(start, end));
        return finalList.size()==intervals.size();

    }
}
