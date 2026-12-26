class Solution {
    public int distinctAverages(int[] nums) {
        HashSet<Double> hs=new HashSet<>();
        Arrays.sort(nums);
        int i=0;
        int j=nums.length-1;
        while(i<j)
        {
            double avg=((double)nums[i]+(double)nums[j])/(double)2;
            hs.add(avg);
            i++;
            j--;
        }
        return hs.size();
    }
}