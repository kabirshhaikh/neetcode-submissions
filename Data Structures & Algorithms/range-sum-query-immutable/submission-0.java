class NumArray {
    private final int[] nums;
    private final int[] prefix;

    public NumArray(int[] nums) {
        this.nums = nums;
        this.prefix = new int[nums.length];

        prefix[0] = nums[0];

        for (int i=1; i<nums.length; i++) {
            prefix[i] = nums[i] + prefix[i-1];
        }
    }
    
    public int sumRange(int left, int right) {
        if (left == 0) {
            return prefix[right];
        }

        return prefix[right] - prefix[left - 1];
    }
}

/**
 * Your NumArray object will be instantiated and called as such:
 * NumArray obj = new NumArray(nums);
 * int param_1 = obj.sumRange(left,right);
 */