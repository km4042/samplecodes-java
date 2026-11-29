public class countdownblockdowhile {
    public static void main(String[] args) {
        int block = 1;
        do {
            System.out.print("Block " + block + ": ");
            int num = 3;
            do {
                System.out.print(num + " ");
                num--;
            } while (num >= 1);
            System.out.println();
            block++;
        } while (block <= 3);
    }
}