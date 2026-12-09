class Solution {
    public int[][] findMatrix(int[] nums) {
        List<List<Integer>> outputList = new ArrayList<>();

        HashMap<Integer, Integer> map = new HashMap<>();
        int maxFreq = Integer.MIN_VALUE;

        for (int i=0; i<nums.length; i++) {
            //grab current number:
            int curr = nums[i];

            //update its count in map:
            map.put(curr, map.getOrDefault(curr, 0) + 1);

            //after updating get its count to update maxFreq:
            maxFreq = Math.max(maxFreq, map.get(curr));
        }

        //now maxFreq of a number will decide how many rows we need in outputList:
        //create maxFreq empty lists in outputList:
        for (int i=0; i<maxFreq; i++) {
            List<Integer> list = new ArrayList<>();
            outputList.add(list);
        }

        //now iterate over map:
        //get the key and count:
        //based on count loop over outputList and in those many rows add key:
        for (Map.Entry<Integer, Integer> m : map.entrySet()) {
            int key = m.getKey();
            int count = m.getValue();
            for (int i=0; i<count; i++) {
                outputList.get(i).add(key);
            }
        }

        //now define return type array: int[][] and dont define the inner array size:
        int[][] output = new int[outputList.size()][];

        for (int i=0; i<outputList.size(); i++) {
            List<Integer> curr = outputList.get(i);
            int[] arr = new int[curr.size()];
            for (int j=0; j<curr.size(); j++) {
                arr[j] = curr.get(j);
            }

            output[i] = arr;
        }

        //return output;
        return output;
    }
}

// {
//     2 -> 2,
//     1 -> 2,
//     3 -> 1
// }

// [
//     [2,1,3],
//     [2,1],
// ]

