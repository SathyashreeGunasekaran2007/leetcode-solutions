class Solution {
    boolean isPossible(int[] bloomDay, int m, int k, int day){
        int flower = 0;
        int bouquet = 0;
        for(int flowerDay : bloomDay){
            if(flowerDay <= day){
                flower++;
                if(flower == k){
                    bouquet++;
                    flower = 0;
                }
            }else{
                flower = 0;
            }
        }
        return bouquet >= m;
    }
    public int minDays(int[] bloomDay, int m, int k) {
        long required = (long)m*k;
        if(required > bloomDay.length){
            return -1;
        }
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        for(int flower : bloomDay){
            min = Math.min(min,flower);
            max = Math.max(max,flower);
        }
        int left = min;
        int right = max;
        while(left <= right){
            int mid = left + (right - left) / 2;
            if(isPossible(bloomDay,m,k,mid)){
                right = mid - 1;
            }else{
                left = mid + 1;
            }
        }
        return left;
    }
}