class Solution {
    public int pivotInteger(int n) {
        if(n == 1) return 1;
        int totalSum = 0;
        for(int i=1 ; i<=n ; i++) {
            totalSum += i;
        }
        int sum = 0;
        for(int i=2 ; i<n ; i++) {
            sum += i - 1;
            if(sum == totalSum - sum - i) return i;
        }
        return -1;
    }
}