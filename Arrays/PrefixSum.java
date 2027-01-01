// Also solved on LeetCode 1480: Running Sum of 1d Array
public class PrefixSum {
    // In place: the original array is overwritten with prefix sums
    public static void pr(int arr[]) {
        for (int i = 1; i < arr.length; i++) {
            arr[i] = arr[i] + arr[i - 1];
        }
    }

    public static void main(String[] args) {
        int arr[] = { 2, 4, 1, 7, 3 };
        pr(arr);

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
