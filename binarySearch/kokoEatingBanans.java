package binarySearch;

import java.util.function.IntPredicate;

public class kokoEatingBanans {
    public int minEatingSpeed(int[] piles, int h) {
        int max = 0;
        for(int p : piles) max = Math.max(p, max);

        return binarySearch(1, max, (mid) -> hoursNeeded(piles, mid) <= h);
        
    }

    private long hoursNeeded(int[] piles, int mid){
        long hoursTakenWhenEatingMidBananaPerHour = 0;

        for(int p : piles){
            hoursTakenWhenEatingMidBananaPerHour += (p + mid - 1) / mid;
        }


        return hoursTakenWhenEatingMidBananaPerHour;
    }

    private int binarySearch(int lo, int hi, IntPredicate pred){
        while( lo < hi){
            int mid = lo + (hi - lo) / 2;
            if(pred.test(mid)){
                hi = mid;
            }else{
                lo = mid + 1;
            }

        }

        return lo;
    }

    public static void main(String[] args) {
        int[] piles = new int[]{3, 6, 7, 11};
        int h = 8;
        kokoEatingBanans k = new kokoEatingBanans();
        System.out.println(k.minEatingSpeed(piles, h));
    }
}
