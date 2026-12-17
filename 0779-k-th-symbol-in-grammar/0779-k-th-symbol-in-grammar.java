class Solution {
    public int kthGrammar(int n, int k) {
        // Base case: Row 1 only has '0'
        if (n == 1 && k == 1) {
            return 0;
        }
        
        // Calculate the midpoint of row n (which is half of 2^(n-1))
        int mid = (int) Math.pow(2, n - 2); // Or use: 1 << (n - 2)
        
        // If k is in the first half, it matches the previous row directly
        if (k <= mid) {
            return kthGrammar(n - 1, k);
        } 
        // If k is in the second half, map it to the first half and flip the bit
        else {
            return kthGrammar(n - 1, k - mid) == 0 ? 1 : 0; // Or: 1 - kthGrammar(n - 1, k - mid)
        }
    }
}
