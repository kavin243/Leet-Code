class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        Arrays.sort(nums1);
        Arrays.sort(nums2);
        int i=0;
        int j=0;
        int n1=nums1.length;
        int n2=nums2.length;
        List<Integer> ans=new ArrayList<>();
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
                ans.add(nums1[i]);
                i++;
                j++;
            }
        }
        int [] arr=new int[ans.size()];
        for(int k=0;k<ans.size();k++)
        {
            arr[k]=ans.get(k);
        }
        return arr;
    }
}