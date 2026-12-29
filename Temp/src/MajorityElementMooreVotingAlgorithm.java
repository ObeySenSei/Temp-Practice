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
/**
 *

 The underlying idea is that we cancel-out different elements against each other. Since the majority element appears more than half the time,
 it will always survive these cancellations. We maintain a candidate and a count. If the current element matches our candidate,
 we increment the count; otherwise, we decrement it. Whenever the count reaches zero, we pick a new candidate.

 The algorithm works in two passes. In the first pass, we use the cancellation principle to identify a potential majority candidate.
 Since the problem does not guarantee that a majority element exists, we perform a second pass to count the candidate's actual occurrences
 and verify whether its frequency exceeds half the array size.

 Eventually, the remaining candidate will be the majority element, provided one exists.


 - Time Complexity: O(n) – We traverse the array once to find the candidate and once more to verify it.
                           That's O(n) + O(n), which simplifies to O(n).

 - Auxiliary Space: O(1) – We only use a fixed number of variables (candidate, count, verifyC, etc.),
                           regardless of how large the input array gets.

 */