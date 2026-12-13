class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        
        int min = 1;
        int max = 0;

        for(int i=0;i<piles.length;i++){
            if(piles[i]>max){
                max = piles[i];
            }
        }

// min is 1
// max is maximum number in the pile.


        while(min<max)
        {
            int mid=(min+max)/2;
            int time=0;

            for (int j = 0; j < piles.length; j++) {

                int quotient = piles[j] / mid;
                int remainder = piles[j] % mid;

                time = time + quotient;

                if (remainder != 0) {
                    time = time + 1;
                }
            }

            if (time <= h) {

                // Speed is too fast, hecnce decrease the rate of consumption by reducint the max to mid, thereby reducing speed. (lower rate is lower speed)
                // Try finding a smaller speed.
                max = mid;

            } else {

                // Speed is too slow, hence increase the rate of consumption by moving the min to mid, thereby increasinf the speed. (higher rate is higher speed)
                // Increase the speed.
                min = mid + 1;
            }
             System.out.println("time : "+ time);
        }
        return min;
    }
}
