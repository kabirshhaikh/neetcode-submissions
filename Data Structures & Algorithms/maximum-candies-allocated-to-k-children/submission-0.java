class Solution {
    public int maximumCandies(int[] candies, long k) {
        // if total candies is less than k then return 0:
        long totalCandies = total(candies);
        if (totalCandies < k) {
            return 0;
        }
        int low = 1;
        int high = maximum(candies);

        while (low < high) {
            int maxCandies = low + (high - low + 1) / 2; //since we want maximum number of candies we have to push low up so for that we will use this formula
            if (isPossible(maxCandies, candies, k)) {
                low = maxCandies; //mid can be the answer
            }
            else {
                high = maxCandies - 1;
            }
        }

        return low;
    }

    // low = 1, high = 7
    // 1 + (7-1 + 1) /2;
    // 1 + (7)/2;
    // 1 + 3 (rounded integer)
    // 4

    public boolean isPossible (int maxCandies, int[] candies, long k) {
        long totalChildrenICanGiveCandies = 0;
        for (int i=0; i<candies.length; i++) {
            totalChildrenICanGiveCandies += candies[i]/maxCandies;
        }

        return totalChildrenICanGiveCandies >= k;
    }

    public int maximum(int[] candies) {
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < candies.length; i++) {
            max = Math.max(max, candies[i]);
        }

        return max;
    }

    public long total(int[] candies) {
        long sum = 0;
        for (int i = 0; i < candies.length; i++) {
            sum += candies[i];
        }

        return sum;
    }
}
