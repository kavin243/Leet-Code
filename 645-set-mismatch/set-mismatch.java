class Solution {
    public int[] findErrorNums(int[] nums) {
        Arrays.sort(nums);
        int[] arr = new int[2];
        // if(nums[0]==nums[1])
        // {
        //     arr[0]=nums[0];
        //     arr[1]=2;
        //     return arr;
        // }
        for (int i = 0; i < nums.length - 1; i++) {
            if (nums[i] == nums[i + 1]) {
                arr[0] = nums[i];

            }
            else if (nums[i+1]-nums[i]==2) {
                arr[1] = nums[i] + 1;
            }
        }
        if (nums[0] != 1) {
            arr[1] = 1;
        } else if (nums[nums.length - 1] != nums.length) {
            arr[1] = nums.length;
        }
        return arr;
    }
}