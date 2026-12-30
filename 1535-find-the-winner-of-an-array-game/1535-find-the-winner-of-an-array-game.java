class Solution {
    public int getWinner(int[] arr, int k) {
        int n = arr.length;
        if(k > n) {
            k = n;
        }
        System.out.print(k);
        Queue<Integer> que = new LinkedList<>();

        for(int i=0 ; i<n ; i++) {
            que.add(arr[i]);
        }

        int ans = 0;
        int ele = que.remove();

        while(!que.isEmpty()) {

            if(ans == k) return ele;
            
            if(ele > que.element()) {
                ans++;
                if(ans == k) return ele;
                que.add(que.remove());
            } else {
                ans = 1;
                que.add(ele);
                ele = que.remove();
            }
        }
        return ans;
    }
}