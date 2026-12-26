class Solution {
    public int[] findMissingAndRepeatedValues(int[][] grid) {
        HashSet <Integer> hs=new HashSet<>();
        int re=0;
        for(int i=0;i<grid.length;i++)
        {
            for(int j=0;j<grid[0].length;j++)
            {
                if(hs.contains(grid[i][j]))
                {
                    re=grid[i][j];
                }
                hs.add(grid[i][j]);
            }
        }
        int [] arr=new int[2];
        arr[0]=re;
        for(int i=1;i<=hs.size()+1;i++)
        {
            if(!hs.contains(i))
            {
                arr[1]=i;
            }
        }
        return arr;
    }
}