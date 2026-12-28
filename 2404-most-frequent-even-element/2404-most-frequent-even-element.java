class Solution {
    public int mostFrequentEven(int[] nums) {
        int n = nums.length;
        HashMap<Integer , Integer> map = new HashMap<>();
        for(int i=0 ; i<n ; i++) {
            if(nums[i] % 2 == 0) {
                map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
            }
        }
        int freq = 0;
        int ans = -1;
        for(int ele : map.keySet()) {
            if(map.get(ele) == freq && ele < ans) {
                ans = ele;
            } else if(map.get(ele) > freq){
                freq = map.get(ele);
                ans = ele;
            }
        }
        
        return ans;
    }
}