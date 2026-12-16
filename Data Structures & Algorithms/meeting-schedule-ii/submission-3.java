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
    public int minMeetingRooms(List<Interval> intervals) {
        if(intervals==null || intervals.size()<1){
            return 0;
        }
        intervals.sort(Comparator.comparingInt(i->i.start));
        PriorityQueue<Integer> queue= new PriorityQueue<>();
        queue.offer(intervals.get(0).end);
        for(int i=1;i<intervals.size();i++){
            if(queue!=null && queue.peek()<=intervals.get(i).start){
                queue.poll();
            }
            queue.offer(intervals.get(i).end);
        }
        return queue.size();
    }
}
