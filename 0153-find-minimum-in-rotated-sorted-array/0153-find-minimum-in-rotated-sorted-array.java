class Solution {
    public int findMin(int[] nums) {
        int left = 0;
        int right = nums.length - 1;
        int res = Integer.MAX_VALUE;
        while(left <= right){
            int mid = left + (right-left)/2;
            if(nums[mid] <= nums[right]){//If right is sorted then the mid is the minimum
                res = Math.min(res,nums[mid]);
                right = mid - 1; //Search in left whether there is minimum in the left
            }else{
                left = mid + 1;
            }
        }
        return res;
    }
}