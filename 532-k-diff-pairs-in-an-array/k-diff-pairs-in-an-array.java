class Solution {
    public int findPairs(int[] nums, int k) {
        Arrays.sort(nums);
        int ans=0;
        HashSet<String> hs=new HashSet<>();
        for(int i=0;i<nums.length;i++)
        {
            for(int j=i+1;j<nums.length;j++)
            {
                if(nums[j]-nums[i]==k)
                {
                    hs.add(""+nums[i]+nums[j]);
                }
            }
        }
        return hs.size();
    }
}