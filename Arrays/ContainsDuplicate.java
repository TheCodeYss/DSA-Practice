import java.util.HashSet;

public class ContainsDuplicate {

    // HashSet remembers what we've seen. O(n)
    public static boolean containsDuplicate(int arr[]) {
        HashSet<Integer> set = new HashSet<>();

        for (int i = 0; i < arr.length; i++) {
            if (set.contains(arr[i])) {
                return true;
            }
            set.add(arr[i]);
        }
        return false;
    }

    public static void main(String[] args) {
        int arr[] = { 1, 2, 3, 4, 5, 1 };
        System.out.println(containsDuplicate(arr)); // true
    }
}
