class Solution {
    public int minimumOperations(int[] nums) {
        int n = nums.length;
        int ans = 0;
        int j = 0;

        while(j < n) {
            boolean isDistinct = true;
            for(int i=j ; i<n ; i++) {
                for(int p=i ; p<n ; p++) {
                    if(i != p && nums[i] == nums[p]) {
                        isDistinct = false;
                        break;
                    }
                }
            }

            if(isDistinct) {
                return ans;
            }

            ans++;
            j += 3;
        }

        return ans;
    }
}