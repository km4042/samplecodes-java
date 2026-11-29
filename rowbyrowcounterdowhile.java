public class rowbyrowcounterdowhile {
    public static void main(String[] args) {

        int row = 1;
        do {
            int col = 1;
            do {
                System.out.print("Row " + row + " Col " + col + "    ");
                col++;
            } while (col <= 9);
            System.out.println();
            System.out.println();
            row++;
        } while (row <= 9);
    }
}