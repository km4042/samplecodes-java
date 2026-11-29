public class invertedtrianglewhile {
    public static void main(String[] args) {
        int row = 9;
        while (row >= 1) {
            int col = 1;
            while (col <= row) {
                System.out.print("* ");
                col++;
            }
            System.out.println();
            row--;
        }
    }
}