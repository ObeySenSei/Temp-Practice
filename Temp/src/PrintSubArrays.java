public class PrintSubArrays {

    public static void main(String[] args) {
        int[] arr = {1, 2, 3};
        print(arr);
    }

    private static void print(int[] arr) {

        for(int start=0; start < arr.length; start++){        // say for 1,

            for(int end=start; end < arr.length; end++){     // say, it will go from 1 to 3 (index 2), then when start updates , end will start from the 1st index i.e 2
                for(int i=start; i<=end; i++){
                    System.out.print(arr[i]);
                }
                System.out.println();
            }

        }
    }
}
