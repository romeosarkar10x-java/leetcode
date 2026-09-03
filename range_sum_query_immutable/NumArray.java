class NumArray {
    int[] nums;
    int[] prefixSums;

    public NumArray(int[] nums) {
        this.nums = nums; 
        this.prefixSums = new int[nums.length];

        prefixSums[0] = nums[0];

        for (int i = 1; i < nums.length; i++) {
            prefixSums[i] = nums[i] + prefixSums[i - 1];
        }
    }
    
    public int sumRange(int left, int right) {
        return prefixSums[right] - (left > 0 ? prefixSums[left - 1] : 0);
    }

    public static void main(String[] args) {
        { // Test 1
            int[] nums = { -2, 0, 3, -5, 2, -1 };
            NumArray numArray = new NumArray(nums);

            System.out.println(numArray.sumRange(0, 2));
            System.out.println(numArray.sumRange(2, 5));
            System.out.println(numArray.sumRange(0, 5));
        }
    }
}
