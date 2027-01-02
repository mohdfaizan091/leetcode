class Solution {
    public int maxSumTwoNoOverlap(int[] nums, int firstLen, int secondLen) {
        return Math.max(
            slide(nums, firstLen, secondLen),
            slide(nums, secondLen, firstLen)
        );
    }

    private int slide(int[] nums, int L, int M) {
        int n = nums.length;
        int i1 = 0, j1 = 0, sum1 = 0;
        int i2 = L, j2 = L, sum2 = 0;

        while (j1 < L) {
            sum1 += nums[j1];
            j1++;
        }
        while (j2 < L + M) {
            sum2 += nums[j2];
            j2++;
        }

        int max1 = sum1;
        int maxTotal = max1 + sum2;

        while (j2 < n) {
            sum1 -= nums[i1];
            sum1 += nums[j1];
            i1++;
            j1++;

            sum2 -= nums[i2];
            sum2 += nums[j2];
            i2++;
            j2++;

            max1 = Math.max(max1, sum1);
            maxTotal = Math.max(maxTotal, max1 + sum2);
        }

        return maxTotal;
    }
}
