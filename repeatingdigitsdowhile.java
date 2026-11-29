public class repeatingdigitsdowhile {
    public static void main(String[] args) {
        int row = 1; 
        do {
            int col = 1;
            do {
                System.out.print(row + " ");
                col++;
            } while (col <= 5);
            System.out.println();
            row++;
        } while (row <= 5);
    }
}
