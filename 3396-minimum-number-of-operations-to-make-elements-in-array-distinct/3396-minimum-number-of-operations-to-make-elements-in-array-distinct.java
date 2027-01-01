class Solution {
    public int minimumOperations(int[] nums) {
        int n = nums.length;
        Set<Integer> st = new HashSet<>();
        int j = n - 2;
        st.add(nums[n - 1]);
        while(j >= 0) {
            if(st.contains(nums[j])) {
                return j/3+1;
            } else {
                st.add(nums[j]);
            }

            j--;
        }

        return 0;
    }
}