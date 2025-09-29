/**
 * iCricket Interface
 * Defines the contract for cricket data operations
 * Contains method signatures for batsman, stadium and runs data
 */
public interface iCricket {
    /**
     * Gets the batsman's name
     * @return batsman name as String
     */
    String getBatsman();

    /**
     * Gets the stadium name where runs were scored
     * @return stadium name as String
     */
    String getStadium();

    /**
     * Gets the total runs scored by batsman at stadium
     * @return runs scored as integer
     */
    int getRunsScored();
}