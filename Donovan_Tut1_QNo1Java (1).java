/*
 Donovan Jude 
 221023210
 */
package donovan_tut1_qno1.java;

/**
 *
 * @author Don
 */
import java.util.Scanner;
import java.text.DecimalFormat;
public class Donovan_Tut1_QNo1Java {
    
    public static void main(String[] args) {
        Scanner kb = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("0.00");
        System.out.println("**************");
        System.out.println("CATERER SYSTEM");
        System.out.println("**************");
        
       
        System.out.print("Number of Pax:");
        int pax = kb.nextInt();
        
        kb.nextLine();
        System.out.print("\n1. Mee Goreng  RM:");
        double Mee=kb.nextDouble();
        double MeeGoreng=Mee*pax;
        
        System.out.print("2. Nasi Goreng RM:");
        double Nasi=kb.nextDouble();
        double nasiLemak=Nasi*pax;
        
        System.out.print("3. Hot Drinks  RM:");
        double Drink=kb.nextDouble();
        double drinkhot=Drink*pax;
        double calculate=MeeGoreng+nasiLemak+drinkhot;
        
        double disc=calculate*0.1;
        double afterdis=calculate-disc;
        
        System.out.println("\nMee Goreng\t"+df.format(Mee)+ " X " +pax+ " = RM"+df.format(MeeGoreng) );
        System.out.println("Nasi Goreng\t"+df.format(Nasi)+ " X " +pax+ " = RM"+df.format(nasiLemak) );
        System.out.println("Hot Drinks\t"+df.format(Drink)+ " X " +pax+ " = RM"+df.format(drinkhot) );
        System.out.println("\nTotal Bill is RM"+df.format(calculate));
        System.out.println("After 10% Discount Bill =  RM"+df.format(afterdis) );
        
      
    }
    
}
