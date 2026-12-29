public class SingleAppearance {

    public static void main(String[] args) {
        int[] arr = {1, 1, 2, 4, 2};
        int result = find(arr);
        System.out.println(result);
    }

    /**  The XOR approach works when every element appears exactly twice except one element, which appears once. */

    private static int find(int[] arr) {
        int ans = 0;

        for(int val : arr){
            ans = ans ^ val;        // First 0^1, then 1^1, 2^4 and so on;
        }
        return ans;
    }
}
