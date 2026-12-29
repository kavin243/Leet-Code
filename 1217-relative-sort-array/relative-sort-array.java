class Solution {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {
        HashMap <Integer,Integer> hm=new HashMap<>();
        TreeSet<Integer> hs=new TreeSet<>();
        int n=arr1.length;
        Arrays.sort(arr1);
        for(int i=0;i<n;i++)
        {
            if(hm.containsKey(arr1[i]))
            {
                hm.put(arr1[i],hm.get(arr1[i])+1);
            }
            else
            {
                hm.put(arr1[i],1);
            }
            hs.add(arr1[i]);

        }
        int c=0;
        for(int i=0;i<arr2.length;i++)
        {
            while(hm.get(arr2[i])!=0)
            {
                arr1[c]=arr2[i];
                hm.put(arr2[i],hm.get(arr2[i])-1);
                c++;
            }
        }
        for(int x:hs)
        {
            while(hm.get(x)!=0)
            {
                arr1[c]=x;
                hm.put(x,hm.get(x)-1);
                c++;
            }
        }
        return arr1;
    }
}