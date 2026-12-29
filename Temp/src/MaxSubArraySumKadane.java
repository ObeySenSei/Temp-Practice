public class MaxSubArraySumKadane {
    public static void main(String[] args) {
        int[] arr = {3, -4, 5, 4, -1, 7, -8};
        int result = findMaxSum(arr);
        System.out.println("The Maximum Sum among elements in the array: " + result);
    }

    private static int findMaxSum(int[] arr) {

        int maxSum = arr[0];       // Set this as the first element of the array. This will also handle array with all negative numbers.
        int currentSum = 0;

        for(int i=0; i<arr.length; i++){
            currentSum = currentSum + arr[i];

            maxSum = Math.max(currentSum, maxSum);

            if(currentSum < 0){
                currentSum = 0;
            }
        }
        return maxSum;
    }
}
