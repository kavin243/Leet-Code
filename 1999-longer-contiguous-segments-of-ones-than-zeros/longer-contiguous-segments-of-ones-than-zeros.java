class Solution {
    public boolean checkZeroOnes(String s) {
        int n=s.length();
        int n1=1,n0=1,mn1=1,mn0=1;
        for(int i=0;i<n;i++)
        {
            char c1=s.charAt(i);
            char c2=s.charAt(i);
            if(c1==c2&&c1=='1')
            {
                n1++;
            }
            else
            {
                mn1=Math.max(mn1,n1);
                n1=1;
            }
            if(c1==c2&&c1=='0')
            {
                n0++;
            }
            else
            {
                mn0=Math.max(mn0,n0);
                n0=1;
            }
        }
        mn1=Math.max(mn1,n1);
        mn0=Math.max(mn0,n0);
        return mn1>mn0;

    }
}