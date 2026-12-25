class Solution {
    public int findMaxK(int[] nums) {
        TreeSet<Integer> ts=new TreeSet<>();
        Arrays.sort(nums);
        for(int i=0;i<nums.length;i++)
        {
            ts.add(nums[i]);
        }
        for(int i=nums.length-1;i>=0;i--)
        {
            if(nums[i]>0&&ts.contains(-1*nums[i]))
            {
                return nums[i];
            }
        }
        return -1;
    }
}