import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class TwoSumHashMap {
    public static void main(String[] args) {
        int[] nums = {5, 2, 11, 7, 15}; // Unsorted array
        int target = 12;
        int[] result = findPair(nums, target);
        System.out.println("Values for target "+ target + ": " + Arrays.toString(result));
    }

    private static int[] findPair(int[] nums, int target) {

        Map <Integer,Integer> Hashmap = new HashMap<>();

        for(int i=0; i< nums.length; i++){

            int second = target - nums[i];         // nums[i] is basically first  (target - first)

            if (Hashmap.containsKey(second)){
                return new int[] {Hashmap.get(second),i};
            } else {
                Hashmap.put (nums[i], i);
            }
        }
        return new int[] {-1,-1};
    }
}
