class Solution {
    boolean isPossible(int[] bloomDay,int m, int k,int day){
        int flower = 0;
        int bouquet = 0;
        for(int flowerDay : bloomDay){//if that flower is bloom
            if(flowerDay <= day){//If the flowerday is 3 then it include 1 and 2 days it must also be included in count
                flower++;
                if(flower == k){//if you got k flowers adjacent increase bouquet count and make flower = 0 and repeat the iteration
                    bouquet++;
                    flower=0;
                }
            }else{
                flower = 0;
            }
        }
        return bouquet >= m;
    }
    public int minDays(int[] bloomDay, int m, int k) {
        long required = (long)m * k;
        if(required > bloomDay.length){//If the number of flowers is greater than the number of flowers then return -1
            return -1;
        }
        int left = Integer.MAX_VALUE;
        int right = Integer.MIN_VALUE;
        for(int day : bloomDay){
            left = Math.min(left,day);
            right = Math.max(right,day);
        }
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