class Solution {
    public long repairCars(int[] ranks, int cars) {
        int min = ranks[0];
        for(int i = 0; i < ranks.length; i++){
            min = Math.min(min,ranks[i]);
        }
        long left = min;
        long right = (long)min * cars * cars;
        while(left <= right){
            long mid = left + (right - left)/2;
            long repairs = 0;
            for(int rank : ranks){
                repairs += Math.sqrt((double)(mid/rank));
            }
            if(repairs >= cars){
                right = mid - 1;
            }else{
                left = mid + 1;
            }
        }
        return left;
    }
}