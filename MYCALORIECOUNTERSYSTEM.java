/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package my.calorie.counter.system;

/**
 *
 * @author Don
 */
import java.util.Scanner;
import java.text.DecimalFormat;

public class MYCALORIECOUNTERSYSTEM {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner kb = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("0.00");
        DecimalFormat dff = new DecimalFormat("0");

        System.out.println("*************************");
        System.out.println("MY CALORIE COUNTER SYSTEM");
        System.out.println("*************************");
        System.out.println("\t");

        System.out.print("Name: ");
        String name = kb.nextLine();
        System.out.println("\t");
        System.out.print("Hi " + name + ", Welcome to our My Calorie Counter System");
        System.out.println("\t");
        String o = kb.nextLine();
        System.out.println("Calorie Needs Per Day");
        System.out.println("*********************");
        System.out.print("Are you a sedentary (little or no exercise) person or a lightly active (light exercise/sports 1-3 days/week)\nperson (S/L):");
        char bt = kb.next().charAt(0);
        if (bt == 'S') {
            System.out.print("Weight(kg):");
            double kg = kb.nextDouble();
            System.out.print("Height(cm):");
            double cm = kb.nextDouble();
            System.out.print("Age:");
            double g = kb.nextDouble();
            double B = (10 * kg) + (6.25 * cm) - (5 * g) + 5;
            System.out.println("Your BMR is " + df.format(B));
            double d = B * 1.2;
            System.out.println(name + ", Your calorie needs per day is " + dff.format(d) + " calories");
            System.out.print("How many meals you took today? ");
            int numMeals = kb.nextInt();
            kb.nextLine();

            int totalCalories = 0;
            int calorieLimit = (int) d;

            for (int i = 1; i <= numMeals; i++) {
                System.out.println("Meal #" + i);
                System.out.print("Calories Intake: ");
                int calories = kb.nextInt();
                kb.nextLine();

                totalCalories += calories;
                int remainingCalories = calorieLimit - totalCalories;
                if (remainingCalories >= 0) {
                    System.out.println("Total Calories taken " + totalCalories);
                    System.out.println("You have " + remainingCalories + " calories intake left");
                } else {
                    int exceededCalories = -remainingCalories;
                    System.out.println("Total Calories taken " + totalCalories);
                    System.out.println("You have exceeded " + exceededCalories + " from the calorie needs");

                }
            }
        } else if (bt == 'L') {
            System.out.print("Weight(kg):");
            double kg = kb.nextDouble();
            System.out.print("Height(cm):");
            double cm = kb.nextDouble();
            System.out.print("Age:");
            double g = kb.nextDouble();
            double B = (10 * kg) + (6.25 * cm) - (5 * g) + 5;
            System.out.println("Your BMR is " + df.format(B));
            double d = B * 1.375;

            System.out.println(name + ", Your calorie needs per day is " + dff.format(d) + " calories");
            System.out.print("How many meals you took today? ");
            int numMeals = kb.nextInt();
            kb.nextLine();

            int totalCalories = 0;
            int calorieLimit = (int) d;

            for (int i = 1; i <= numMeals; i++) {
                System.out.println("Meal #" + i);
                System.out.print("Calories Intake: ");
                int calories = kb.nextInt();
                kb.nextLine();

                totalCalories += calories;
                int remainingCalories = calorieLimit - totalCalories;
                if (remainingCalories >= 0) {
                    System.out.println("Total Calories taken " + totalCalories);
                    System.out.println("You have " + remainingCalories + " calories intake left");
                } else {
                    int exceededCalories = -remainingCalories;
                    System.out.println("Total Calories taken " + totalCalories);
                    System.out.println("You have exceeded " + exceededCalories + " from the calorie needs");

                }
            }

        } else {
            System.out.println("Invalid input");
        }

    }
}
