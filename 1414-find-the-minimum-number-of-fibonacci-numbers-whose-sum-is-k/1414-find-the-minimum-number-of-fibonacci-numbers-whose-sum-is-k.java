class Solution {
    public int findMinFibonacciNumbers(int k) {
        List<Integer> fib = new ArrayList<>();

        fib.add(1);
        fib.add(1);

        while (true) {
            int n = fib.size();
            int next = fib.get(n - 1) + fib.get(n - 2);

            if (next > k) break;

            fib.add(next);
        }

        int count = 0;

        for (int i = fib.size() - 1; i >= 0 && k > 0; i--) {
            if (fib.get(i) <= k) {
                k -= fib.get(i);
                count++;
            }
        }

        return count;
    }
}