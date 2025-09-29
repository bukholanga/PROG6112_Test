/**
 * Question 1: Cricket Runs Array Application
 * Displays total runs scored by batsmen at different stadiums
 * Uses 2D arrays for data storage and processing
 */
import java.util.Scanner;

public class CricketRunsArrayApp {
    public static void main(String[] args) {
        // 1. Declare and initialize arrays
        String[] stadiums = {"Kingsmead", "St Georges", "Wanderers"};
        String[] batsmen = {"Jacques Kallis", "Hashim Amla", "AB de Villiers"};
        int[][] runs = new int[3][3]; // 3 stadiums x 3 batsmen

        // 2. Get user input for runs data
        Scanner input = new Scanner(System.in);

        System.out.println("=== CRICKET RUNS DATA ENTRY ===");
        for (int i = 0; i < stadiums.length; i++) {
            for (int j = 0; j < batsmen.length; j++) {
                System.out.print("Enter the number runs scored by " + batsmen[j] + " at " + stadiums[i] + ": ");
                runs[i][j] = input.nextInt();
            }
        }

        // 3. Print Runs Scored Report
        System.out.println("\n=== RUNS SCORED REPORT ===");

        for (int j = 0; j < batsmen.length; j++) {
            for (int i = 0; i < stadiums.length; i++) {
                System.out.println(batsmen[j] + " runs scored at " + stadiums[i] + ": " + runs[i][j]);
            }
            System.out.println(); // Empty line between batsmen
        }

        // 4. Calculate and print stadium totals
        int[] stadiumTotals = new int[stadiums.length];
        System.out.println("=== TOTAL RUNS AT STADIUMS ===");

        for (int i = 0; i < stadiums.length; i++) {
            int total = 0;
            for (int j = 0; j < batsmen.length; j++) {
                total += runs[i][j];
            }
            stadiumTotals[i] = total;
            System.out.println(stadiums[i] + "\t" + total);
        }

        // 5. Find stadium with most runs
        int maxIndex = 0;
        for (int i = 1; i < stadiumTotals.length; i++) {
            if (stadiumTotals[i] > stadiumTotals[maxIndex]) {
                maxIndex = i;
            }
        }
        System.out.println("\n=== STADIUM WITH THE MOST RUNS: " + stadiums[maxIndex] + " ===");

        input.close();
    }
}