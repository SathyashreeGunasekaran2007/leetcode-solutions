class Solution {
    public int[] sortedSquares(int[] nums) {
        //Two pointer approach
        int left = 0;
        int right = nums.length - 1;
        int[] arr = new int[nums.length];
        int index = arr.length - 1;
        while(left <= right){
            int leftsquare = nums[left] * nums[left];
            int rightsquare = nums[right] * nums[right];
            if(leftsquare > rightsquare){
                arr[index] = leftsquare;
                left++;
                index--;
            }else{
                arr[index] = rightsquare;
                right--;
                index--;
            }
        }
        return arr;
    }
}