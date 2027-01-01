// LeetCode 121: Best Time to Buy and Sell Stock
// Idea: walk through the days once.
//   buy = lowest price seen so far
//   profit today = today's price - buy
//   mp = best profit seen so far
// Time: O(n), Space: O(1)
public class Stocks {
    public static int stocks(int[] arr) {
        int mp = 0;                      // max profit so far
        int buy = Integer.MAX_VALUE;     // lowest price so far

        for (int i = 0; i < arr.length; i++) {
            int cp = arr[i];             // current price

            if (buy > cp) {              // found a cheaper day to buy
                buy = cp;
            }

            int profit = cp - buy;       // sell today, bought at the lowest price
            if (mp < profit) {
                mp = profit;
            }
        }
        return mp;
    }

    public static void main(String[] args) {
        int[] arr = {7, 1, 5, 3, 6, 4};
        System.out.println(stocks(arr));                  // 5
        System.out.println(stocks(new int[]{7, 6, 4, 3})); // 0 (prices only fall)
    }
}
