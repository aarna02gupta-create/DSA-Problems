import java.util.Arrays;

public class NonoverlappingIntervals {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[1], b[1])); // sort by end time thats why a[1],b[1]
        int lastend = intervals[0][1]; // save the end, interval 0 is kept here
        int removed = 0;
        for (int i = 1; i < intervals.length; i++) { // Check the remaining intervals one by one
            // Starts before the last kept one ends, so they overlap
            if (intervals[i][0] < lastend) {
                removed++; // remove the current one
            } else {
                lastend = intervals[i][1]; // keep it and move the boundary
            }
        }

        return removed;
    }

    public static void main(String[] args) {
        NonoverlappingIntervals output = new NonoverlappingIntervals();
        int[][] intervals = { { 1, 2 }, { 2, 3 }, { 3, 4 }, { 1, 3 } };
        System.out.println(output.eraseOverlapIntervals(intervals));
    }
}