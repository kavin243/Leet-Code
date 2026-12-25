class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        Arrays.sort(nums1);
        Arrays.sort(nums2);
        int n1=nums1.length;
        int n2=nums2.length;
        LinkedHashSet <Integer> lhs=new LinkedHashSet<>();
        int i=0,j=0;
        while(i<n1&&j<n2)
        {
            if(nums1[i]<nums2[j])
            {
                i++;
            }
            else if(nums1[i]>nums2[j])
            {
                j++;
            }
            else
            {
                lhs.add(nums1[i]);
                i++;
                j++;
            }
        }
        int [] arr=new int[lhs.size()];
        int c=0;
        for(int x:lhs)
        {
            arr[c++]=x;
        }
        return arr;
    }
}