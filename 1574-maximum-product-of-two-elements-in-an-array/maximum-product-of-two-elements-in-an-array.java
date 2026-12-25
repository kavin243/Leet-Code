class Solution {
    public int maxProduct(int[] nums) {
        Arrays.sort(nums);
        int m1 = 0, m2 = 0;

        //m1 = nums[0] * nums[1];

        m2 = (nums[nums.length - 1]-1) * (nums[nums.length - 2]-1);
        return Math.max(m1, m2);
    }
}