class Solution {
    public int[] sortArrayByParityII(int[] nums) {
        int [] arr=new int[nums.length];
        int c=0;
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]%2==0)
            {
                arr[c]=nums[i];
                c=c+2;
            }
        }
        c=1;
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]%2!=0)
            {
                arr[c]=nums[i];
                c=c+2;
            }
        }
        return arr;
    }
}