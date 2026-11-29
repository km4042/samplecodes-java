public class coordinatepairgenwhile {
    public static void main(String[] args) {
        int x = 1;
        while (x <= 10) {
            int y = 1;
            while (y <= 15) {
                System.out.print("(" + x + ", " + y + ") ");
                y++;
            }
            System.out.println();
            x++;
        }
    }
}
