package binarySearch;

import java.util.function.IntPredicate;

public class CapacityToShipDDays {
    
     public int shipWithinDays(int[] weights, int days) {
        int lo = 0; 
        int hi = 0;

        for(int weight: weights){
            lo = Math.max(weight, lo);
            hi += weight;
        }

        return firstLowestCapacity(lo, hi, (mid) -> daysCalculate(weights, mid) <= days);
    }


    private int daysCalculate(int[] weights, int cap){
        int days = 1;
        int load = 0;

        for(int w : weights){
            if( load + w > cap){
                days++;
                load = 0;
            }

            load += w;
        }

        return days;
    }

    private int firstLowestCapacity(int lo, int hi, IntPredicate predicate){
        while( lo < hi ){
            int mid = lo + (hi - lo) / 2;
            if(predicate.test(mid)){
                hi = mid;
            }else{
                lo = mid + 1;
            }
        }

        return lo;
    }
}
