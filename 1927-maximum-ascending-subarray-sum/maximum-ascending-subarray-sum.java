class Solution {
    public int maxAscendingSum(int[] nums) {
        int max=nums[0],sum=nums[0];
        //sum+=nums[i];
        for(int i=0;i<nums.length-1;i++)
        {
            if(nums[i]<nums[i+1])
            {
                // sum+=(nums[i]);
                sum+=nums[i+1];
            }
            else
            {
                // sum=nums[i];
                max=Math.max(max,sum);
                sum=nums[i+1];
            }
            max=Math.max(max,sum);
            
        }
        // if(nums[nums.length-1]>nums[nums.length-2])
        // {
        //     sum+=nums[nums.length-1];
        //     max=Math.max(sum,max);
        // }
        // if(max==0)
        // {
        //     Arrays.sort(nums);
        //     return nums[nums.length-1];
        // }
        // else
        // {
        //     return max;
        // }
        return max;
    }
}