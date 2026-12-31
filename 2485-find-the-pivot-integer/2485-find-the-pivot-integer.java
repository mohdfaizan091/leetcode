class Solution {
    public int pivotInteger(int n) {
        if(n == 1) return 1;
        int firstSum = 0;
        for(int i=2 ; i<=n ; i++) {
            firstSum += i - 1;
            int lastSum = 0;
            for(int j=i+1; j<=n ; j++) {
                lastSum += j;
            }

            if(lastSum == firstSum) return i;
        }

        return -1;
    }
}