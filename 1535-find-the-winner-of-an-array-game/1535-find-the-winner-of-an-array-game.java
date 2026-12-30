class Solution {
    public int getWinner(int[] arr, int k) {
        int currWinner=arr[0];
        int streak=0;
        for(int i=1;i<arr.length;i++){
            if(currWinner>arr[i]){
                streak++;
            }
            else{
                currWinner=arr[i];
                streak=1;
            }
            if(streak==k){
                return currWinner;
            }
        }
        return currWinner;
    }
}