class Solution {
    public void duplicateZeros(int[] nums) {
        int n=nums.length;
        int[] arr=new int[n];
        int c=0;
        for(int i=0;i<n&&c<nums.length;i++)
        {
            if(nums[i]==0&&c<n-1)
            {
                arr[c++]=0;
                arr[c++]=0;
            }
            else
            {
                arr[c++]=nums[i];
            }
        }
        for(int i=0;i<n;i++)
        {
            nums[i]=arr[i];
        }
    }
}