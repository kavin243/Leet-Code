class Solution {
    public int removeDuplicates(int[] nums) {
        HashMap<Integer,Integer> hm=new HashMap<>();
        LinkedHashSet<Integer> hs=new LinkedHashSet<>();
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
            hs.add(nums[i]);
        }
        int ans=0,a=0;
        for(int x:hs)
        {
            for(int i=0;i<Math.min(2, hm.get(x));i++)
            {
                nums[a++]=x;
            }
        }
        for(int x:hs)
        {
            if(hm.get(x)>=2)
            {
                ans+=2;
            }
            else
            {
                ans+=hm.get(x);
            }
        }
        return ans;
        
    }
}