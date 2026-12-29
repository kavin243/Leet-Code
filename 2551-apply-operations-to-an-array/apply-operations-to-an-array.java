class Solution {
    public int[] applyOperations(int[] nums) {
        int n=nums.length;
        int [] arr=new int[n];
        int [] arr1=new int[n];
        for(int i=0;i<n-1;i++)
        {
            if(nums[i]==nums[i+1])
            {
                nums[i]=nums[i]*2;
                nums[i+1]=0;
                i++;
            }
        }
        int i=0;
        int j=0;
        while(i!=n)
        {
            if(nums[i]==0)
            {
                i++;
            }
            else
            {
                nums[j]=nums[i];
                i++;
                j++;
            }
        }
        while(j!=n)
        {
            nums[j]=0;
            j++;
        }
        return nums;
    }
}