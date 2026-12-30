class Solution {
    public int findSpecialInteger(int[] arr) {
        int n = arr.length;
        int num = arr[0];
        int maxc = 1;
        int c = 1;
        for (int i = 0; i < n - 1; i++) {
            if (arr[i] == arr[i + 1]) {
                c++;
            } else {
                if (maxc < c) {
                    maxc = c;
                    num = arr[i];
                    //c=1;
                }
                c = 1;
            }
        }
        if (maxc < c) {
            num = arr[n - 1];
        }
        if (maxc * 4 >= n) {
            return num;
        }
        return num;
    }
}