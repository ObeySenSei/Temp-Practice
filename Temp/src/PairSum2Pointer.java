import java.util.Arrays;

public class PairSum2Pointer {

    public static void main(String[] args) {
        int[] arr = {2, 7, 11, 15};        /// Remember array will be sorted
        int target = 9;
        int[] result = findPair(arr,target);
        System.out.print(Arrays.toString(result));

//      System.out.print(arr[result[0]] + ", " + arr[result[1]]);
    }

    private static int[] findPair(int[] arr, int target) {

        int start = 0;
        int end = arr.length - 1;

        while (start < end){

            int sum = arr[start] + arr[end];

            if(sum > target){
                end--;
            }

            else if (sum < target){
                start++;

            } else {
                return new int[]{start, end};
            }
        }
        return new int[] {};
    }
}
