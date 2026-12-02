class Solution {
    public List<String> buildArray(int[] target, int n) {
        List<String> ans=new ArrayList<>();
        int l=target.length;
        int c=target[l-1];
        int a=0;
        for(int i=1;i<=c;i++)
        {
            if(i==target[a])
            {
                ans.add("Push");
                a++;
            }
            else
            {
                ans.add("Push");
                ans.add("Pop");
            }
        }
        return ans;
    }
}