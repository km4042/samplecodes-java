import java.util.Scanner;
public class expensetracker {
    public static void main(String[] args) {
      Scanner input = new Scanner(System.in);

      while (true) {

            System.out.println("┌───────────────────────────────────────────────────────────────┐");
            System.out.println("|                                                               |");
            System.out.println("|         s y s T E A M :  W E E K L Y   E X P E N S E          |"); 
            System.out.println("|                          T R A C K E R                        |");
            System.out.println("|                                                               |");
            System.out.println("└───────────────────────────────────────────────────────────────┘");
            System.out.print  ("   Enter your total weekly allowance: P ");
            double allowance = input.nextDouble();






            int DAYS = 5;
            int CATEGORIES = 3;

            String[]days = {"Monday","Tuesday","Wednesday","Thursday","Friday"};
            String[]categories = {"Food And Snack","Transportation","Class Supplies"};

            double[][]expense = new double [DAYS][CATEGORIES];

            double total = 0;

            double exceeded = 0;

            double[]cattotal = new double [3];

            double[]daystotal = new double [5];

            double expensive = 0;

            int a;
            int b;








            System.out.println("─────────────────────────────────────────────────────────────────");
            System.out.println("   Day       Category         Expense (PHP)     Total Per Day");

            for (a = 0; a < DAYS; a++){
              System.out.println("   " + days[a]);
              for (b = 0; b < CATEGORIES; b++){
                System.out.print("   . . . . . " + categories[b] + " . P ");
                expense[a][b] = input.nextDouble();
                total += expense[a][b];
              }
            }
            if (total > allowance) {
              exceeded = total - allowance;
            } else {
              exceeded = 0;
            }




            for (b = 0; b < CATEGORIES; b++) {
              for (a = 0; a < DAYS; a++) {
                cattotal[b] += expense[a][b];
              }
            }






            for (a = 0; a < DAYS; a++) {
              for (b = 0; b < CATEGORIES; b++) {
                  daystotal[a] += expense[a][b];
                }
            }
            input.nextLine();










            int c = 0;
            for (a = 0; a < DAYS; a++) {
              if (daystotal[a] > daystotal[c]) {
                c = a;
              }
            }







            System.out.println("─────────────────────────────────────────────────────────────────");
            System.out.println("   Summary");
            System.out.println("   Day       Category         Expense (PHP)     Total Per Day");
            for (a = 0; a < DAYS; a++){
              System.out.println("   " + days[a]);
              for (b = 0; b < CATEGORIES; b++){
                System.out.println("   . . . . . " + categories[b] + " . P "+ expense[a][b]);
              }
              System.out.println("   . . . . . . . . . . . . . . . . . . . . . . . P " + daystotal[a]);
            }
            System.out.println("─────────────────────────────────────────────────────────────────");
            System.out.println("   Total . . . . . . . . . . . . . . . . . . . . P " + total);
            System.out.println("   Exceeded Expense. . . . . . . . . . . . . . . P " + exceeded);
            System.out.println("   Most Expensive Day. . . . . . . . . . . . . . "   + days[c]);
            System.out.println("─────────────────────────────────────────────────────────────────");
            System.out.println("   Food And Snack. . . . . . . . . . . . . . . . P " + cattotal[0]);
            System.out.println("   Transportation. . . . . . . . . . . . . . . . P " + cattotal[1]);
            System.out.println("   Class Supplies. . . . . . . . . . . . . . . . P " + cattotal[2]);
            System.out.println("─────────────────────────────────────────────────────────────────");
            System.out.print("   Restart Program? Y / N : ");
            String restart = input.nextLine();
            if (restart.equals("Y") || restart.equals("y")) {
            } else {
              input.close();
              break;
            }
      }
    }
}      
    
