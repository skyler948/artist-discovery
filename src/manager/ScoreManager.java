package manager;

import artist.Artist;
import main.Main;
import tree.BinaryTree;

import java.util.ArrayList;

public class ScoreManager {

    private Main main;

    /**
     * BinaryTree that holds all artists sorted by their score. Average score is used as the root and is not a real artist in the database.
     */
    private BinaryTree scoreTree;

    public ScoreManager(Main main) {
        this.main = main;
        this.scoreTree = new BinaryTree();

        ArrayList<Artist> artists = new ArrayList<>(main.getDatabaseManager().getArtists());

        Artist averageArtist = new Artist(main, calculateAverageScore(artists)); // John Artist
        scoreTree.insert(averageArtist);

        insertArtists(artists);
    }

    /**
     * Calculates the average artist score
     * @param artists the ArrayList of artists to be used
     * @return average artist score
     */
    private float calculateAverageScore(ArrayList<Artist> artists) {
        float total = 0;
        for (Artist artist : artists) {
            total += artist.getScore();
        }
        return total / artists.size();
    }

    /**
     * Creates the binary tree
     * @param artists the ArrayList of artists to be used
     */
    private void insertArtists(ArrayList<Artist> artists) {
        for (Artist artist : artists) {
            scoreTree.insert(artist);
        }
    }

    /**
     * Gets the artist with the nearest input score from the binary search tree
     * @param score input score to be used
     * @return one nearest artist from the binary search tree
     */
    public Artist getNearestArtistFromScore(float score) {
        return scoreTree.nearest(score);
    }

    /**
     * Calculates a singular score for one answer
     * @param answer the answer
     * @param weight the weight from the question
     * @return the score for an answer
     */
    public static float calculateAnswerScore(int answer, float weight) {
        return ((answer + 1) * 10) * weight;
    }

    /**
     * Calculates the user score based on their answers
     * @param answers user byte array of answers
     * @return the user's score
     */
    public float calculateUserScore(byte[] answers) {
        float score = 0;
        for (int i = 0; i < answers.length; i++) {
            score += calculateAnswerScore(answers[i], main.getQuestionManager().getQuestionWeights().get(i));
        }
        return score;
    }

    /**
     * @return an ArrayList of artists determined from the binary tree
     */
    public ArrayList<Artist> getArtistsFromTree() { return scoreTree.toList(); }

}
