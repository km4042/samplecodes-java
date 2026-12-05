import java.util.Scanner;
public class main2 {
    public static void main(String[] args) {
      Scanner input = new Scanner(System.in);

      while (true) {

            /* PART 1 TITLE SCREEN AT INPUT NG ALLOWANCE */
            System.out.println("┌───────────────────────────────────────────────────────────────┐");
            System.out.println("|                                                               |");
            System.out.println("|         s y s T E A M :  W E E K L Y   E X P E N S E          |"); 
            System.out.println("|                          T R A C K E R                        |");
            System.out.println("|                                                               |");
            System.out.println("└───────────────────────────────────────────────────────────────┘");
            System.out.print  ("   Enter your total weekly allowance: P ");
            double allowance = input.nextDouble();






            //PART 2 DECLARE NG KAILANGANG VARIABLES

            //represents 5 days and 3 categories
            int DAYS = 5;
            int CATEGORIES = 3;

            //arrays nag rerepresent ng days at categories. gagamitin ng table sa PART 3
            String[]days = {"Monday","Tuesday","Wednesday","Thursday","Friday"};
            String[]categories = {"Food And Snack","Transportation","Class Supplies"};

            //array na may 5 rows 3 columns dyan para syang storage maiinput un pera
            double[][]expense = new double [DAYS][CATEGORIES];

            //total  ng lahat ng inimput na pera ng user. ggamitin sa part 3
            double total = 0;

            //mga sobra na gastos
            double exceeded = 0;

           //mga total kada category
            double[]cattotal = new double [3];

            //mga total kada araw
            double[]daystotal = new double [5];

            //pinaka expensive na araw
            double expensive = 0;

            //variable gagamitin ng mga loops para maayos at paulit paulit 
            // tagabilang na variables
            int a;
            int b;








            //PART 3 TABLE OF EXPENSES BY DAYS AND CATEGORY AND CALCULATE NG TOTAL EXPENSE EXCEEDED EXPESNSE
            System.out.println("─────────────────────────────────────────────────────────────────");
            System.out.println("   Day       Category         Expense (PHP)     Total Per Day");

            //a = 0; -- nirepresent ung days sa part nato. 0 kase para magstart sa index 0. days[0] is "Monday"
            //outer loop stops only when a = 4; sa index 4 or "Friday"
            for (a = 0; a < DAYS; a++){

              //day[Da1] -- nag start sa index 0 tas pataas ng pataas 
              System.out.println("   " + days[a]);

              //b = 0; represents categories. kagaya ng a dapat mag start sa index 0 categories[0] is "Food and Snacks"
              //inner loop stops only when b = 2 dahil index 2 is "Class supply" ung huling element
              for (b = 0; b < CATEGORIES; b++){

                //categories[D2] nagstart sa index 0 pataas ng pataas
                System.out.print("   . . . . . " + categories[b] + " . P ");

                //iinput ng user dto un pera. note: C1 lang tumataas sa innerloop
                expense[a][b] = input.nextDouble();

                //kinocompute dto un total ng lahat ng expense parehas lang sa "total = total + expense[D1][C1];"
                total += expense[a][b];
              }
            }
            if (total > allowance) {
              exceeded = total - allowance;
            } else {
              exceeded = 0;
            }








            // PART 4 CALCULATE TOTAL PER CATEGORY
            // b = 0 magstart sa index 0; mag end pag b = 2;
            for (b = 0; b < CATEGORIES; b++) {

              // a = 0; mag start sa index 0. mag stop sa a = 4; expense[4] = "Friday"
              for (a = 0; a < DAYS; a++) {
                
                //kinocompyte total kada category
                //parehas lang daystotal = daystotal + expense[a][b];
                cattotal[b] += expense[a][b];
              }
            }







            // PART 5 TOTAL NG EXPENSE KADA ARAW
            // tong loop nato kinacalculate un sum kada row ng array (kada araw)
            // a = 0; mag start sa index 0.
            // outer loop stops only when a = 4; 
            for (a = 0; a < DAYS; a++) {

              //inner loop stops when b = 2;
              //magsisimula yan sa index 0. 
              for (b = 0; b < CATEGORIES; b++) {

                //kinocompute total kada araw parehas lang ng daystotal = daystotal + expense[a][b];
                //"b" lang tumataas sa inner loop 
                  daystotal[a] += expense[a][b];
                }
            }
            input.nextLine();










            // PART 6 CALCULATE MOST EXPENSIVE DAY
            // c = 0; dahil index 0 at kinocompare ng isa isa ng index 0 yung sarili nya 
            // mga values ng daystotal hanggang makuha un most expensive day
            int c = 0;
            for (a = 0; a < DAYS; a++) {
              // uuli ng uulit ang loop hanggang
              // masmalaki na si daystotal[a] sa daystotal[c]
              if (daystotal[a] > daystotal[c]) {
                //c = a; para matandaan kung anong araw un may most expensive
                c = a;
              }
            }








            //PART 7 DISPLAY ALL EXPENSES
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

            // PART 8 END SCREEN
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
    
