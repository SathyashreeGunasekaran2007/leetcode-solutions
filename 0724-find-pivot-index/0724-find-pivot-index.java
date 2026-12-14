class Solution {
    public int pivotIndex(int[] arr) {
        int totalsum = 0;
        for(int i = 0; i < arr.length; i++){
            totalsum += arr[i];
        }
        int leftsum = 0;
        for(int j = 0; j < arr.length; j++){
            int rightsum = totalsum - leftsum - arr[j];
            if(leftsum == rightsum){
                return j;
            }
            leftsum += arr[j];
        }
        return -1;
    }
}