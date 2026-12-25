class Solution {
    public int maxProductDifference(int[] nums) {
        Arrays.sort(nums);
        int m1=nums[0]*nums[1];
        int m2=nums[nums.length-1]*nums[nums.length-2];
        return m2-m1;
    }
}