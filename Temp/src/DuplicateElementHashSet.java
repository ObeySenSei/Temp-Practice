import java.util.HashSet;
import java.util.Set;

public class DuplicateElementHashSet {
    public static void main(String[] args) {

        int[] arr = {1, 3, 4, 2, 2};
        int result = findDuplicate(arr);
        System.out.println("The duplicate element in the Array: "+ result);
    }

    private static int findDuplicate(int[] arr) {

        Set<Integer> set = new HashSet<>();       // This Data Structure contains Linear Space Complexity O(N)

        for(int value : arr){
            if (set.contains(arr[value])){
                return arr[value];
            } else {
                set.add(arr[value]);
            }
        }
        return -1;
    }
}
