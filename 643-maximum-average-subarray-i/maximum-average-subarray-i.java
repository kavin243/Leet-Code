class Solution {
    public double findMaxAverage(int[] nums, int k) {
        double max=(double)Integer.MIN_VALUE;
        double sum=0;
        for(int i=0;i<k;i++)
        {
            sum+=(double)nums[i];
        }
        double maxsum=sum;
        for(int i=k;i<nums.length;i++)
        {
            sum=sum-(double)nums[i-k]+(double)nums[i];
            maxsum=Math.max(sum,maxsum);
        }
        return maxsum/(double)k;
    }
}