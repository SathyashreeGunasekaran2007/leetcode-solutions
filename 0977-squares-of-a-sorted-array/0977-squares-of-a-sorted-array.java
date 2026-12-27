class Solution {
    public int[] sortedSquares(int[] nums) {
        int[] res = new int[nums.length];
        int left = 0;
        int right = nums.length - 1;
        int index = res.length - 1;
        while(left <= right){
            int leftsquare = nums[left] * nums[left];
            int rightsquare = nums[right] * nums[right];
            if(leftsquare > rightsquare){
                res[index] = leftsquare;
                left++;
                index--;
            }else{
                res[index] = rightsquare;
                right--;
                index--;
            }
        }
        return res;
    }
}