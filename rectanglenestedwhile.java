public class rectanglenestedwhile {
    public static void main(String[] args) {
        int size = 9;
        int row = 1;
        while (row <= size) {
            int col = 1;
            while (col <= size * 2) {
                System.out.print("* ");
                col++;
            }
            System.out.println();
            row++;
        }
    }
}
