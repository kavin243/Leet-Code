class Solution {
    public int peakIndexInMountainArray(int[] arr) {
        int max=arr[0];
        int maxi=0;
        for(int i=0;i<arr.length;i++)
        {
            if(max<arr[i])
            {
                max=arr[i];
                maxi=i;
            }
        }
        return maxi;
    }
}