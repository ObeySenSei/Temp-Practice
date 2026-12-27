import java.util.Arrays;

public class MajorityElement2 {
    public static void main(String[] args) {
        int[] arr = {1 ,1, 2, 3, 3, 2, 2, 2, 2};        /// Remember array will be sorted
        int result = findVal(arr);
        System.out.print(result);
    }
    private static int findVal(int[] arr) {
        if (arr.length == 0) return -1;

        Arrays.sort(arr);

        int count = 1;
        int ans = arr[0];   /// let's select the first element as our potential ans

        for(int i=1; i<arr.length; i++){

            if(arr[i]==arr[i-1]){
                count++;
            }
            else {
                count = 1;
                ans = arr[i];        /// In that case we rest our count value and make the NEXT ELEMENT i as our potential ans.
            }
            if (count > arr.length / 2){
                return ans;
            }
        }
        return -1;
    }
}
/**

 For your Sorting + Frequency Counting approach to Majority Element:
 Time Complexity: O(n log n)
 Breakdown:
 Operation	                 Complexity
 Arrays.sort(arr)	         O(n log n)
 Initialising variables     	O(1)
 Traversing the array	        O(n)
 Comparing adjacent elements	O(1) per iteration

 Therefore: O(n log n) +O (n) = O(n log n)

 Space Complexity
This depends on Java's sorting implementation.
 - Arrays.sort(int[]) uses Dual-Pivot Quicksort.
 - Its auxiliary workspace is O(log n) in the typical implementation.

 Therefore, for your implementation:
 Complexity	Value
 Time	O(n log n)
 Auxiliary Space	O(log n) typically
 Extra variables (count, ans)	O(1)
 */
