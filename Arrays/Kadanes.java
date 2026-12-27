public class Kadanes {
    // cs = best sum of a subarray ending at this index, ms = best seen so far. O(n)
    public static void k(int arr[]) {
        int ms = Integer.MIN_VALUE;
        int cs = 0;

        for (int i = 0; i < arr.length; i++) {
            cs += arr[i];

            if (cs > ms) {
                ms = cs;
            }

            if (cs < 0) {
                cs = 0;
            }
        }

        System.out.println(ms);
    }

    public static void main(String[] args) {
        int arr[] = { -2, 2, -6, 8, 9, 4, 8, -5 };
        k(arr);
    }
}
