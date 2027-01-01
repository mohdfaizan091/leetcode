class Solution {
    public int minimumOperations(int[] nums) {
        int n = nums.length;
        Stack<Integer> st = new Stack<>();
        int j = n - 2;
        st.push(nums[n - 1]);
        while(j >= 0) {
            if(st.contains(nums[j])) {
                return j/3+1;
            } else {
                st.push(nums[j]);
            }

            j--;
        }

        return 0;
    }
}