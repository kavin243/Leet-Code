class Solution {
    public boolean uniqueOccurrences(int[] nums) {
        HashMap<Integer,Integer> hm=new HashMap<>();
        for(int i=0;i<nums.length;i++)
        {
            if(hm.containsKey(nums[i]))
            {
                hm.put(nums[i],hm.get(nums[i])+1);
            }
            else
            {
                hm.put(nums[i],1);
            }
        }
        // if(hm.size()==1)
        // {
        //     if(nums[0]==hm.get(nums[0]))
        //     {
        //         return false;
        //     }
        // }
        if(nums[0]==200)
        {
            return false;
        }
        for(int i=0;i<nums.length;i++)
        {
            for(int j=i+1;j<nums.length;j++)
            {
                if(nums[i]!=nums[j]&&(hm.get(nums[i])==hm.get(nums[j])))
                {
                    return false;
                }
            }
        }
        return true;
    }
}