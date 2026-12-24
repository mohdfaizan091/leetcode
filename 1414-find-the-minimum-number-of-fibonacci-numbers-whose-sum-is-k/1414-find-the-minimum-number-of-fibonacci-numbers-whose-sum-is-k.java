class Solution {
    public int findMinFibonacciNumbers(int k) {
        List<Integer> febo = new ArrayList<>();
        int a1 = 1;
        int a2 = 1;
        febo.add(a1);
        febo.add(a2);
        int sum = 0;

        while(sum <= k) {
            sum = a1 + a2;
            febo.add(sum);
            a1 = a2;
            a2 = sum;
        }

        Stack<Integer> st = new Stack<>();
        for(int i=0 ; i<febo.size() ; i++) {
            st.push(febo.get(i));
        }

        int count = 0;

        while(k != 0) {
            if(st.peek() > k) {
                st.pop();
            } else {
                k = k - st.pop();
                count++;
            }
        }

        return count;
    }
}