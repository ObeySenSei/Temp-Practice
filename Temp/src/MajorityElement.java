import java.util.Arrays;

public class MajorityElement {

    public static void main(String[] args) {
        int[] arr = {1 ,1, 2, 2, 1, 2, 2};        /// Remember array will be sorted
        int result = findVal(arr);
        System.out.print(result);
    }

    public static int findVal(int[] arr){

        int n = arr.length;

        for(int value : arr){
            int count = 0;

            for(int element : arr){
                if(value==element){
                    count++;
                }
            }
            if (count > n/2){
                return arr[value];
            }
        }
        return -1;
    }
}
