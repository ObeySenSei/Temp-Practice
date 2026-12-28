import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class RepeatedNMissing {
    public static void main(String[] args) {
        int[][] grid = {
                {9, 1, 7},
                {8, 9, 2},
                {3, 4, 6},
        };

        int[] result = findMissingAndRepeatedValues(grid);
        System.out.println("Repeated and Missing Values: " + Arrays.toString(result));
    }

    private static int[] findMissingAndRepeatedValues(int[][] grid) {

        int n = grid.length;
        int a = -1, b = -1;

        Set<Integer> set = new HashSet<>();

        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){

                if(set.contains(grid[i][j])){
                    a = grid[i][j];

                } else {
                    set.add(grid[i][j]);
                }
            }
        }
        int totalElements = n*n;
        for(int i=1; i<= totalElements; i++){
            if(!set.contains(i)){
                b = i;
                break;
            }
        }
        return new int[] {a,b};
    }
}
