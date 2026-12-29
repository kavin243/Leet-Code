class Solution {
    public int longestMonotonicSubarray(int[] nums) {
        int in=1,mi=1,d=1,md=1;
        for(int i=0;i<nums.length-1;i++)
        {
            if(nums[i]<nums[i+1])
            {
                in++;
            }
            else
            {
                mi=Math.max(mi,in);
                in=1;
            }
            if(nums[i]>nums[i+1])
            {
                d++;
            }
            else
            {
                md=Math.max(md,d);
                d=1;
            }
        }
        mi=Math.max(mi,in);
        md=Math.max(d,md);
        return Math.max(mi,md);
    }
}