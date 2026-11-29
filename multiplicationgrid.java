public class multiplicationgrid {
    public static void main(String[] args) {
        int size = 10;
        for (int row = 1; row <= size; row++) {
            for (int col = 1; col <= size; col++) {
                System.out.print(row * col + " ");
            }
            System.out.println();
        }
    }
}
