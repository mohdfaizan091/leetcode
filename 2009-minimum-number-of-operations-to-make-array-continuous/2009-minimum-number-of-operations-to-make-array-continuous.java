
class Solution {
    public int minOperations(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);

        int m = 1;
        for (int i = 1; i < n; i++) {
            if (nums[i] != nums[i - 1]) {
                nums[m++] = nums[i];
            }
        }

        int ans = n;
        for (int i = 0; i < m; i++) {
            int  maxAllowed = nums[i] + n - 1;
            int rightBound = upperBound(nums, maxAllowed, i, m);
            int kept = rightBound - i;
            ans = Math.min(ans, n - kept);
        }

        return ans;
    }

    
    public int upperBound(int[] nums, long target, int lo, int hi) {
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (nums[mid] > target) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return lo;
    }
}
