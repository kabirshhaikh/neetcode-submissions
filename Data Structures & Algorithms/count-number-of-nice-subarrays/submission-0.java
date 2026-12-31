class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, 1); //accounts for running prefix sum 0 and its freq as 1

        int sum = 0;
        int output = 0;

        for (int i=0; i<nums.length; i++) {
            int curr = nums[i];
            if (curr % 2 != 0) {
                sum += 1; //why 1, because problem asks for odd counts so 1 everything else 0
            }
            else {
                sum += 0;
            }

            //now check if we have seen this sum before?
            if (map.containsKey(sum - k)) {
                output += map.get(sum - k);
            }

            //update the freq:
            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }

        return output;
    }
}

// nums = [2,1,2]

// here i am considerng even number as 1 and odd as 0.
// {
//     0 -> 1 //0 accounts for prefix sum 0 and 1 as its frequenecy.
// }

// i=0
// 2 since 2 is even i will count it as 1. 
// sum = 1
// output = 0
// 1 - k(1) = 0
// 1 - 1= 0
// do we have 0 as key in the map, yes.
// so increment output with count of map.get(sum-k -> 1 - 1 = 0) which is value 1
// so output = 1
// enter current sum and its freq in map:
// {
//     0 -> 1,
//     1 -> 1
// }


// i=1
// sum = 1
// current number is 1 which is odd so its 0.
// so sum = 1 + 0 = 1
// sum = 1
// now sum - k is it there in map?
// 1 - 1 = 0
// yes 0 is there in map, so we increment output with its count:
// output = previous 1 and current 1 so 2.
// output = 2
// now we get current sum and increment its count
// {
//     0 -> 1,
//     1 -> 2
// }

// i = 2
// current numebr is 2 so even number in our case we consider it as 1
// sum = 1 + 1 = 2
// sum = 2
// sum - k
// 2 - 1 =1 
// do we have 1 in the map yes.
// increment output with its count
// output = 2 + 2 = 4
// so final output = 4.
// {
//     0 -> 1,
//     1 -> 2,
//     2 -> 1
// }






