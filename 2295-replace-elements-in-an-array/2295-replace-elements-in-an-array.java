class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int n = operations.length;
        
        for (int i = n - 1; i >= 0; i--) {
            int key = operations[i][0];
            int val = operations[i][1];

            if (map.containsKey(val)) {
                map.put(key, map.get(val));
            } else {
                map.put(key, val);
            }
        }
        
        int m = nums.length;
        for (int i = 0; i < m; i++) {
            if (map.containsKey(nums[i])) {
                nums[i] = map.get(nums[i]);
            }
        }
        
        return nums;
    }
}
