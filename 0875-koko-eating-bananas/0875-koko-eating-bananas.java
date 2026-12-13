
class Solution {
    public int minEatingSpeed(int[] piles, int h) {

        int max = 0;

        for(int x : piles) {
            max = Math.max(max, x);
        }

        int low = 1;
        int high = max;
        int ans = max;

        while(low <= high) {

            int k = low + (high - low) / 2;

            long hours = 0;

            for(int x : piles) {
                hours += (x + (long)k - 1) / k;
            }

            if(hours <= h) {
                ans = k;
                high = k - 1;
            }
            else {
                low = k + 1;
            }
        }

        return ans;
    }
}
