class Solution {
    public int pivotInteger(int n) {
        if(n == 1) return 1;
        int[] pre = new int[n];
        for(int i=0 ; i<n ; i++) {
            pre[i] = i + 1;
        }

        for(int i=1 ; i<n ; i++) {
            pre[i] = pre[i - 1] + pre[i];
        }

        for(int i=1 ; i<n-1 ; i++) {
            if(pre[i - 1] == pre[n - 1] - pre[i]) return i + 1;
        }
        return -1;
    }
}