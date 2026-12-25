class Solution {
    public int findLucky(int[] arr) {
        HashMap<Integer,Integer> hm=new HashMap<>();
        for(int i=0;i<arr.length;i++)
        {
            if(hm.containsKey(arr[i]))
            {
                hm.put(arr[i],hm.get(arr[i])+1);
            }
            else
            {
                hm.put(arr[i],1);
            }
            
        }
        Arrays.sort(arr);
        for(int i=arr.length-1;i>=0;i--)
        {
            if(arr[i]==hm.get(arr[i]))
            {
                return hm.get(arr[i]);
            }
        }
        return -1;
        
    }
}