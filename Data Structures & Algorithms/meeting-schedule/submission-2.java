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
        intervals.sort(Comparator.comparing(i -> i.start));

        for(int i = 1; i < intervals.size(); i++) {
            Interval a = intervals.get(i-1);
            Interval b = intervals.get(i);
            boolean allowed = a.start >= b.end || a.end <= b.start;
            if(!allowed) return false;
        }

        return true;
    }
}
