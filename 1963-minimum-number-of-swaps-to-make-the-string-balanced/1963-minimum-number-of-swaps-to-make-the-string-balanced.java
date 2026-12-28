class Solution {
    public int minSwaps(String s) {
        int n = s.length();
        int i = 0;
        int j = n - 1;
        int open = 0;
        int closed = 0;
        int count = 0;
        while(i <= j) {
            char ch = s.charAt(i);

            if(ch == '[') {
                open++;
            } else {
                closed++;
            }
            i++;

            if(closed > open)  {
                while(s.charAt(j) != '[') {
                    j--;
                }
                j--;
                closed--;
                open++;
                count++;
            }
        }

        return count;
    }
}