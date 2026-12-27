class Solution {
    public int maximumSum(int[] arr) {
        int n = arr.length;
        int maxSum = arr[0];
        int currSum = 0; 
        int ans = arr[0];

        for (int i = 1; i < n; i++) {
        
            currSum = Math.max(maxSum, currSum + arr[i]);
            
            maxSum = Math.max(arr[i], maxSum + arr[i]);
            
            ans = Math.max(ans, Math.max(maxSum, currSum));
        }

        return ans;
    }
}
