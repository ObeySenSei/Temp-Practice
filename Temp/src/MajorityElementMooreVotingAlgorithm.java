public class MajorityElementMooreVotingAlgorithm {

    public static void main(String[] args) {
        int[] arr = {3, 1, 2, 2, 3, 2, 1, 2, 2};        /// Remember array will be sorted
        int result = findVal(arr);
        System.out.print(result);
    }
    private static int findVal(int[] arr) {
        int ans = 0;
        int count = 0;

        for (int i = 0; i < arr.length; i++) {

            if (count == 0) {
                ans = arr[i];
            }
            if (ans == arr[i]) {
                count++;
            } else {
                count--;
            }
        }

        int verifyC = 0;

        for (int i : arr) {
            if (ans == i) {
                verifyC++;
            }
        }
        if (verifyC > arr.length / 2) {
            return ans;
        }
        return -1;
    }
}
