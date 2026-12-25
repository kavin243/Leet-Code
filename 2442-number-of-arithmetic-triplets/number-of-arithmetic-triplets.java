class Solution {
    public int arithmeticTriplets(int[] nums, int diff) {
        Arrays.sort(nums);
        int ans=0;
        for(int i=0;i<nums.length;i++)
        {
            for(int j=i+1;j<nums.length;j++)
            {
                for(int k=j+1;k<nums.length;k++)
                {
                    if(nums[j]-nums[i]==nums[k]-nums[j]&&nums[j]-nums[i]==diff)
                    {
                        ans++;
                    }
                }
            }
        }
        return ans;
    }
}