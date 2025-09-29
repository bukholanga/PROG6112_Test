/**
 * RunApplication Class
 * Main application class to demonstrate cricket report system
 * Instantiates CricketRunsScored and generates reports
 */
import java.util.Scanner;

public class RunApplication {
    /**
     * Main method - entry point of the application
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Get user input for cricket data
        System.out.print("The cricketer name: ");
        String batsman = input.nextLine();

        System.out.print("Enter the stadium: ");
        String stadium = input.nextLine();

        System.out.print("Enter the total runs scored by " + batsman + " at " + stadium + ": ");
        int runsScored = input.nextInt();

        // Create CricketRunsScored object using constructor
        CricketRunsScored cricketReport = new CricketRunsScored(batsman, stadium, runsScored);

        // Generate and display the report
        cricketReport.printReport();

        // Close scanner to prevent resource leak
        input.close();

        System.out.println("\n*** Report generated successfully! ***");
    }
}