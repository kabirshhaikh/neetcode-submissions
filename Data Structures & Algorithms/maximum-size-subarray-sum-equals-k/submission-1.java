class Solution {
    public int maxSubArrayLen(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();

        //i am gonna enter 0, -1 in map which means prefix sum 0 initally seen at
        //index -1:
        map.put(0, -1);

        int sum = 0;
        int maxSize = 0;

        for (int i=0; i<nums.length; i++) {
            //add current number to prefix running sum:
            sum += nums[i];

            //now check if we have sum - k in map:
            //if yes then calculate the length and update maxSize:
            if (map.containsKey(sum - k)) {
                int length = i - map.get(sum - k); //i is current index
                maxSize = Math.max(maxSize, length);
            }

            //update map:
            map.putIfAbsent(sum, i);

            //the reason i am using putIfAbsent is because i dont want to override
            //the sum if it already exists by changing its value meaning last seen
            //index
        }

        return maxSize;
    }
}

// [2,-2,4,-1,2], k = 3
// i=0
// maxSize=0
// sum=2
// so 2-3 = -1 we dont have key of that.
// insert sum 2 if not present with index 0
// {
//     0, -1,
//     2 -> 0,
// }

// i=1
// maxSize=0
// sum=0
// so 0-3=-3 we dont have key. we dont update the key 0 with new index.saying because sum is 0
// {
//     0 -> -1,
//     2 -> 0
// }

// i=2
// maxSize=0
// sum=4
// 4-3=1. we dont have key with 1
// {
//     0 -> -1,
//     2 -> 0,
//     4 -> 2
// }

// i=3
// sum=3
// 3-3=0 yes we have seen at -1 so now we calculate the length
// length = 3 + (-1) = 3 + 1 = 4
// maxSize = Math.max(maxSize which is 0, 4)
// so maxSize = 4

// {
//      0 -> -1,
//     2 -> 0,
//     4 -> 2,
//     3 -> 3
// }

// i=4
// sum=3+2=5
// 5-3=2
// we have seen 2 at index 0.
// now calulcate length:
// length = current index which is 4 + 0 which is last seen index when key was 2
// maxSize=Math.max(maxSize which is 4, 4);
// so maxSize=4;
// {
//       0 -> -1,
//     2 -> 0,
//     4 -> 2,
//     3 -> 3,
//     5 -> 4 
// }