class Solution {
    public int mostFrequentEven(int[] nums) {
        int n = nums.length;
        int freq = 0;
        int ans = -1;

        for(int i=0 ; i<n ; i++) {
            int ele = nums[i];
            if(ele % 2 == 0) {
                int currFreq = 0;
                for(int j=0 ; j<n ; j++) {
                    if(ele == nums[j]) currFreq++;
                }
                if(currFreq == freq && ele < ans) {
                    ans = ele;
                } else if(currFreq > freq) {
                    ans = ele;
                    freq = currFreq;
                }
            }
        }

        return ans;
    }
}