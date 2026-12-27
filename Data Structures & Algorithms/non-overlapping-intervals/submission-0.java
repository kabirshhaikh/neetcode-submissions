class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        //first sort the array:
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        //output counter:
        int counter = 0;

        int[] prev = intervals[0];

        for (int i=1; i<intervals.length; i++) {
            int[] curr = intervals[i];
            int prevEnd = prev[1];
            int currStart = curr[0];
            int currEnd = curr[1];

            if (prevEnd > currStart) {
                counter++;
                prev[1] = Math.min(prevEnd, currEnd);
            }
            else {
                prev = curr;
            }
        }

        return counter;
    }
}

// [[1,4],[2,10],[4,5],[5,6]]

// prev = [1,4]
// loop:
// curr = [2,10], there is an overlap increment counter but set
// prev = Math.min(prevEndTime, currEndTime);
// prev = [1,4]

// curr = [4,5] same no overlap continue

// curr = [5,6] no overlap continue.

// loop ends and counter == 1
