class Solution {
    public int findLucky(int[] arr) {
        int n = arr.length;
        int ans = 0;
        for(int i=0 ; i<n ; i++) {
            int count = 0;
            int ele = arr[i];
            for(int j=0 ; j<n ; j++) {
                if(ele == arr[j]) {
                    count++;
                }
            }
            if(count == ele) {
                ans = Math.max(count , ans);
            }
        }
        return ans == 0 ? -1 : ans;
    }
}