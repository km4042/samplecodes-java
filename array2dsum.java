public class array2dsum {
    public static void main(String[] args) {
        int[][] grid = {
            {10, 20, 30},
            {40, 50, 60}
        };
        int total = 0;

        for (int[] row : grid) {
            for (int val : row) {
                total += val;
            }
        }
        System.out.println("Total sum: " + total);
    }
}