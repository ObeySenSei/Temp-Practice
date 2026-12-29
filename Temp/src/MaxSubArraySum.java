public class MaxSubArraySum {
    public static void main(String[] args) {
        int[] arr = {3, -4, 5, 4, -1, 7, -8};
        int result = findMaxSum(arr);
        System.out.println("The Maximum Sum among elements in the array: " + result);
    }

    private static int findMaxSum(int[] arr) {

        int maxSum = 0;

        for(int start=0; start < arr.length; start++){
            int currentSum = 0;

            for(int end=start; end < arr.length; end++){

                currentSum = currentSum + arr[end];   // This optimization has only been made possible because of the contiguous property of sub-arrays.

                if(currentSum > maxSum){
                    maxSum = currentSum;
                }
            }

        }
        return maxSum;
    }
}


