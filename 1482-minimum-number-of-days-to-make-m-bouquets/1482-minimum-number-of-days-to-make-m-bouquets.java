class Solution {
    int n;
    public int minDays(int[] bloomDay, int m, int k) {
        n = bloomDay.length;
        int max = Integer.MIN_VALUE;
        int ans = -1;

        for(int i=0 ; i<n ; i++) {
            max = Math.max(max , bloomDay[i]);
        }

        int low = 0;
        int high = max;

        while(low <= high) {
            int mid = low + (high - low) / 2;
            boolean isBloom = bloomCalculation(bloomDay , m , k , mid);
            if(isBloom) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid  + 1;
            }
        }

        return ans;
    }

    public boolean bloomCalculation(int[] nums , int m , int k , int day) {
        int i = 0;
        int K = 0;
        int ans = 0;
        while(i < n) {
            if(nums[i] <= day) {
                K++;
            } else {
                K = 0;
            }
            if(K == k) {
                ans++;
                if(ans == m) return true;
                K = 0;
            }
            i++;
        }

        return ans == m;
    }
}