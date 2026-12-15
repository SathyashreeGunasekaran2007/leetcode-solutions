class Solution {
    public long minimumTime(int[] time, int totalTrips) {
        long min = Integer.MAX_VALUE;
        for(int i = 0; i < time.length; i++){
            min = Math.min(min,time[i]);
        }
        long left = min;
        long right = (long)min * totalTrips;
        while(left <= right){
            long mid = left + (right-left)/2;
            long trips = 0;
            for(int t : time){
                trips += mid / t;
            }
            if(trips >= totalTrips){
                right = mid - 1;
            }else{
                left = mid + 1;
            }
        }
        return left;
    }
}