public class PairsInArray {
    public static void pair(int arr[]) {
        int last = arr.length - 1;

        for (int i = 0; i <= last; i++) {
            for (int j = i + 1; j <= last; j++) {
                System.out.println(arr[i] + " , " + arr[j]);
            }
        }
    }

    public static void main(String[] args) {
        int arr[] = { 1, 2, 3, 4, 5 };
        pair(arr);
    }
}
