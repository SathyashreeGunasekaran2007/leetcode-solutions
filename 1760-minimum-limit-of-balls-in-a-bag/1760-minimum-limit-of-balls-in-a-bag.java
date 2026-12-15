class Solution {
    public int minimumSize(int[] nums, int maxOperations) {
        int left = 1;
        int max = 0;
        for(int i = 0; i < nums.length; i++){
            max = Math.max(max,nums[i]);
        }
        int right = max;//the minimum can obtain only within the max of the array
        while(left <= right){
            int mid = left + (right - left)/2;
            long operation = 0;
            for(int i = 0; i < nums.length; i++){
                operation += (nums[i] - 1)/mid;//to find the no of divisions and this formula automatically ceils the answer
            }
            if(operation <= maxOperations){//search in the left side if there is any other minimum operations
                right = mid - 1;
            }else{
                left = mid + 1;//else search the minimum in the right
            }
        } 
        return left;  
    }
}