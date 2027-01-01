class Solution {
    public int minimumOperations(int[] nums) {
        int n = nums.length;
        Stack<Integer> st = new Stack<>();
        int j = n - 2;
        st.push(nums[n - 1]);
        while(j >= 0) {
            if(!st.contains(nums[j])) {
                st.push(nums[j]);
            } else {
                break;
            }

            j--;
        }

        if(j < 0) return 0;
        if(j == 0) return 1;

        int length = j + 1;
        if(length % 3 == 0) return length / 3;
        return ((length / 3) + 1);
    }
}