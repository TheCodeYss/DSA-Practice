// LeetCode 42: Trapping Rain Water
// Idea: water on top of a bar = min(tallest bar to its left, tallest bar to its right) - its own height
//   1. maxLeft[i]  = tallest bar from index 0 to i
//   2. maxRight[i] = tallest bar from index i to the end
//   3. add up min(maxLeft[i], maxRight[i]) - height[i] for every bar
// Time: O(n), Space: O(n)
public class TrappingRainWater {
    public static int trapWater(int[] arr) {
        int[] maxLeft = new int[arr.length];
        int[] maxRight = new int[arr.length];
        int trapped = 0;

        // tallest bar seen from the left
        maxLeft[0] = arr[0];
        for (int i = 1; i < arr.length; i++) {
            maxLeft[i] = Math.max(maxLeft[i - 1], arr[i]);
        }

        // tallest bar seen from the right (loop goes backwards)
        maxRight[arr.length - 1] = arr[arr.length - 1];
        for (int j = arr.length - 2; j >= 0; j--) {
            maxRight[j] = Math.max(maxRight[j + 1], arr[j]);
        }

        // water level is the SMALLER of the two walls
        for (int i = 0; i < arr.length; i++) {
            int waterLevel = Math.min(maxLeft[i], maxRight[i]);
            trapped += waterLevel - arr[i];
        }
        return trapped;
    }

    public static void main(String[] args) {
        int[] arr = {4, 2, 0, 3, 2, 5};
        System.out.println(trapWater(arr));   // 9
        System.out.println(trapWater(new int[]{0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1}));   // 6
    }
}
