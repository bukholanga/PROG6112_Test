/**
 * CricketRunsScored Class
 * Extends Cricket abstract class
 * Responsible for generating cricket runs reports
 */
public class CricketRunsScored extends Cricket {

    /**
     * Constructor for CricketRunsScored class
     * Calls superclass constructor to initialize inherited data
     * @param batsman The batsman's name
     * @param stadium The stadium name
     * @param runsScored Total runs scored by batsman at stadium
     */
    public CricketRunsScored(String batsman, String stadium, int runsScored) {
        // MUST be first line - call to superclass constructor
        super(batsman, stadium, runsScored);
    }

    /**
     * Prints the cricket runs report in specified format
     * Uses getter methods from superclass to display data
     * Follows exact output format as per requirements
     */
    public void printReport() {
        System.out.println("\nBATSMAN RUNS SCORED REPORT");
        System.out.println("**************************");
        System.out.println("CRICKET PLAYER: " + getBatsman());
        System.out.println("STADIUM: " + getStadium());
        System.out.println("TOTAL RUNS SCORED: " + getRunsScored());
        System.out.println("**************************");
    }
}