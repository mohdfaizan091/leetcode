class Solution {
    public int[] mostCompetitive(int[] nums, int k) {
        int[] ans = new int[k];
        int n = nums.length;
        Stack<Integer> st = new Stack<>();
        st.push(0);
        for (int i = 1; i < n; i++) {
            while (!st.isEmpty() && nums[i] < nums[st.peek()] && st.size() - 1 + n - i >= k) {
                st.pop();
            }
            if (st.size() < k) {
                st.push(i);
            }
        }
        for (int i = k - 1; i >= 0; i--) {
            ans[i] = nums[st.pop()];
        }
        return ans;
    }
}
