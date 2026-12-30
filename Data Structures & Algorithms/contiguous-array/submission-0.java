class Solution {
    public int findMaxLength(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, -1);
        int k = 0;

        int sum = 0;
        int maxSize = 0;

        //now the main part:
        //if current number in nums is 0 then we convert it as -1 

        for (int i=0; i<nums.length; i++) {
            //increment prefix running sum:
            int curr = nums[i];

            if (curr == 0) {
                sum += -1;
            }
            else {                sum += 1;
            }

            //check if currentRunningSum - k is present in map?
            //if yes then calculate length and update maxSize:
            if (map.containsKey(sum - k)) {
                int length = i - map.get(sum-k);
                maxSize = Math.max(maxSize, length);
            }
            

            //0 is -1 and 1 is 1

            //put entry only if absent, because we dont want to override first seen
            //index for this prefix sum:
            map.putIfAbsent(sum, i);
        }

        return maxSize;
    }
}

//so when we want to find something of equal types like count equal number of 
//1 and 0 in contigous array then we flip 0 as -1 and keep 1 as 1 only.
//the logic is to maintain running sum and add sum as key and value as earliest index
//where this sum was found only if not present add it in the hashmap.
//doing this we can calculate the length of the longest contigous array.
//here our k becomes 0. and we have to look for currentPrefix - k
//first entry in the map will be (0, -1), where 0 accounts for initial prefix sum of
//0 and -1 means the earliest index seen.


// bef = [0,1,1,0,1,0]
// aft = [-1,1,1,-1,1,-1]

// i=0
// sum=-1
// max=0
// sum - k which is 0 is it there in hashmap no.
// -1-0=-1
// {
//     0 -> -1
//     -1 -> 0
// }


// i=1
// sum=0
// max=0
// 0-0=0
// yes we have 0 in the map
// calculate length = i(1) - (-1) = 1 + 1 = 2
// maxsize = 2
// put sum as 0 with index only if absent otherwise leave it
// {
//     0 -> -1
//     -1 -> 0
// }

// i=2
// sum=1
// 1-0=1
// we dont have 1 as key in map
// maxsize = 2
// {
//     0 -> -1
//     -1 -> 0
//     1 -> 2
// }

// i=3
// sum=0
// 0-0=0
// yes we have key 0 in map.
// calculate length = i(3) - (-1) = 3 + 1 = 4
// maxsize = 4
// dont put key as 0 and value as index 3 because it present
// {
//     0 -> -1
//     -1 -> 0
//     1 -> 2
// }

// i=4
// sum=1
// 1-0=1
// yes we have key 1 in map.
// calculate length = i(4) - 2 = 4 - 2 = 2
// maxsize = Math.max(4, 2)
// so maxsize = 4
// dont put key as 1 and value as index 4 because it present
// {
//     0 -> -1
//     -1 -> 0
//     1 -> 2
// }

// i=5
// sum=0
// 0-0=0
// yes we have key 0 in map.
// calculate length = i(5) - (-1) = 5 + 1 = 6
// maxsize = Math.max(4, 6)
// so maxsize = 6
// dont put key as 0 and value as index 5 because it present
// {
//     0 -> -1
//     -1 -> 0
//     1 -> 2
// }

// so final answer is 6