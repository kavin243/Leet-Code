class Solution {
    public boolean check(int[] nums) {
        int n=nums.length;
        int [] arr=new int[n+n];
        int c=n;
        for(int i=0;i<n;i++)
        {
            arr[i]=nums[i];
            arr[c++]=nums[i];
        }
        int maxc=0,c1=1;
        for(int i=0;i<n+n-1;i++)
        {
            if(arr[i]<=arr[i+1])
            {
                c1++;
            }
            else
            {
                // if(c1>maxc)
                // {
                //     maxc=c1;
                    c1=1;
                
            }
            maxc = Math.max(maxc, c1);
        }
        if(maxc>=n)
        {
            return true;
        }
        else
        {
            return false;
        }
    }
}