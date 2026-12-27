class Solution {
    public boolean canBeEqual(int[] target, int[] arr) {
        Arrays.sort(target);
        Arrays.sort(arr);
        if(Arrays.toString(target).equals(Arrays.toString(arr)))
        {
            return true;
        }
        else 
        {
            return false;
        }
    }
}