public class trianglenestedforloop {
    public static void main(String[] args) {
        for (int row = 1; row <= 60; row++) {
            for (int col = 1; col <= row; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
