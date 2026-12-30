class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int sum=0;
        int n=arr.length;
        for(int i=0;i<k;i++)
        {
            sum+=arr[i];
        }
        //int maxsum=Integer.MIN_VALUE;
        int ans=0;
        if(sum/k>=threshold)
        {
            ans++;
        }
        for(int i=k;i<n;i++)
        {
            sum=sum-arr[i-k];
            sum=sum+arr[i];
            if(sum/k>=threshold)
            {
                ans++;
            }
        }
        return ans;

    }
}