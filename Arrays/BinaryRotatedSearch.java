
public class BinaryRotatedSearch {

    public static int BS(int[] arr, int target) {

        int si = 0;
        int ei = arr.length - 1;

        while (si <= ei) {

            int mid = si + (ei - si) / 2;

            // Target found
            if (arr[mid] == target) {
                return mid;
            }

            // Left half is sorted
            if (arr[si] <= arr[mid]) {

                // Target lies in left sorted half
                if (target >= arr[si] && target < arr[mid]) {
                    ei = mid - 1;
                } else {
                    si = mid + 1;
                }

            } else {

                // Right half is sorted
                if (target > arr[mid] && target <= arr[ei]) {
                    si = mid + 1;
                } else {
                    ei = mid - 1;
                }
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        int[] arr = {6, 7, 8, 1, 2, 3, 4, 5};

        int target = 4;

        System.out.println(BS(arr, target));
    }
}
