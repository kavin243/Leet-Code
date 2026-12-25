class Solution {
    public long maximumTripletValue(int[] nums) {
        long max=-1;
        long pro=1;
        for(int i=0;i<nums.length;i++)
        {
            for(int j=i+1;j<nums.length;j++)
            {
                for(int k=j+1;k<nums.length;k++)
                {
                    pro=(long)(nums[i]-nums[j])*(long)nums[k];
                    max=(long)Math.max(pro,max);
                }
            }
        }
        if(max>0)
        return max;
        else
        return 0;
    }
}