class Solution { 
    public int findTheWinner(int n, int k) { 
        Queue<Integer> qt = new LinkedList<>(); 
        for (int i = 1; i <= n; i++) { 
            qt.add(i); 
        } 
        
        while (qt.size() > 1) { 
            int K = 1; 
            while (K != k) { 
                int ele = qt.remove(); 
                qt.add(ele); 
                K++; 
            } 
            qt.remove(); 
        } 
        
        return qt.remove(); 
    } 
}
