/**
 * Abstract Cricket Class
 * Implements iCricket interface and provides common functionality
 * Serves as base class for cricket data management
 */
public abstract class Cricket implements iCricket {
    // Private variables for encapsulation and data hiding
    private String batsman;
    private String stadium;
    private int runsScored;

    /**
     * Constructor to initialize cricket data
     * @param batsman The batsman's name
     * @param stadium The stadium name where runs were scored
     * @param runsScored Total runs scored by batsman at stadium
     */
    public Cricket(String batsman, String stadium, int runsScored) {
        this.batsman = batsman;
        this.stadium = stadium;
        this.runsScored = runsScored;
    }

    /**
     * Implementation of getBatsman from iCricket interface
     * @return batsman name
     */
    @Override
    public String getBatsman() {
        return batsman;
    }

    /**
     * Implementation of getStadium from iCricket interface
     * @return stadium name
     */
    @Override
    public String getStadium() {
        return stadium;
    }

    /**
     * Implementation of getRunsScored from iCricket interface
     * @return runs scored
     */
    @Override
    public int getRunsScored() {
        return runsScored;
    }
}