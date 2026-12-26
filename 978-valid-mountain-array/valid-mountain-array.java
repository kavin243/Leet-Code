class Solution {
    public boolean validMountainArray(int[] arr) {
        int max=arr[0];
        int maxi=0;
        if(arr.length<=2)
        {
            return false;
        }
        for(int i=1;i<arr.length;i++)
        {
            if(max<arr[i])
            {
                max=arr[i];
                maxi=i;
            }
        }
        if(maxi==arr.length-1||maxi==0)
        {
            return false;
        }
        int i=0,j=arr.length-1;
        while(i<maxi||j>maxi)
        {
            if(i<maxi)
            {
                if(!(arr[i]<arr[i+1]))
                {
                    return false;
                }
                i++;
            }
            if(j>maxi)
            {
                if(!(arr[j]<arr[j-1]))
                {
                    return false;
                }
                j--;
            }
        }
        return true;

        
    }
}