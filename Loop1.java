/*Donovan jude
/*221023210
 */
package loop1;

import java.util.Scanner; 
import java.text.DecimalFormat;
public class Loop1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner kb = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("0.00");
        
        int i;
        double total = 0; //accumulator for (i=1; i<=5;i=i+1)
        {
            System.out.print("Hours>");
            int hours = kb.nextInt();
            System.out.print("Rate> ");
            double rate = kb.nextDouble();
            double pay = hours * rate;
            System.out.println("Pay is $" + df.format(pay) + "\n");
            total = total + pay;
        }
        System.out.println("All employees processed");
        System.out.println("Total Payroll is $" + df.format(total));
        
    }
    
}



