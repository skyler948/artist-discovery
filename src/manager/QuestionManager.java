package manager;

import input.Validation;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class QuestionManager {

    public static final byte DAY_QUESTION = 0;
    private static final byte BACK = -2;

    private File questionFile;

    /**
     * ArrayList that holds all questions read from the questions.txt file
     */
    private ArrayList<String> questions;
    /**
     * ArrayList that holds all question maximums read from the questions.txt file
     */
    private ArrayList<Byte> questionMaximums;
    /**
     * ArrayList that holds all question weights read from the questions.txt file
     */
    private ArrayList<Float> questionWeights;

    /**
     * Byte array that holds the user's answers. Populated at the end of the queryQuestions function
     */
    private byte[] answers;
    /**
     * Stack that holds the user's answers, acts as an undo function and is used to populate the answers array
     */
    private Stack<Byte> answerStack;

    public QuestionManager(String path) throws FileNotFoundException {
        questionFile = new File(path);
        questions = new ArrayList<>();
        questionMaximums = new ArrayList<>();
        questionWeights = new ArrayList<>();

        if (!questionFile.exists() || !questionFile.isFile()) {
            throw new FileNotFoundException("Path does not point to a file.");
        }

        int line = 0;
        Scanner scanner = new Scanner(questionFile);
        while (scanner.hasNextLine()) {
            line++;
            if (line % 2 != 0) {
                questions.add(scanner.nextLine());
            } else {
                String[] questionValues = scanner.nextLine().split(",");
                questionMaximums.add(Byte.parseByte(questionValues[0]));
                questionWeights.add(Float.parseFloat(questionValues[1]));
            }
        }
        scanner.close();

        answers = new byte[questions.size()];
    }

    /**
     * Gets answers from user
     * @param scanner the Scanner object to take user input
     */
    public void queryQuestions(Scanner scanner) {
        answerStack = new Stack<>();
        System.out.println("Give an answer to each question.");
        System.out.println("Type \"back\" to go back a question");

        while (answerStack.size() != answers.length) {
            byte i = (byte) answerStack.size();
            System.out.println(questions.get(i));

            byte answer = validationLoop(scanner, i);

            if (answer == BACK && i != 0) {
                System.out.println("Undoing last question...");
                answerStack.pop();
            } else if (answer != BACK) {
                answerStack.add(answer);
            }
        }

        int i = answers.length - 1;
        while (!answerStack.isEmpty()) {
            answers[i] = answerStack.pop();
            i--;
        }
    }

    /**
     * Validates an answer for a question
     * @param scanner the Scanner object to take user input
     * @param question the question index
     * @return a number between the question maximum and zero if the input is valid. Will return -1 if the input is invalid or -2 if the input is "back"
     */
    private byte validationLoop(Scanner scanner, byte question) {
        byte answer;

        do {
            String input = scanner.nextLine().toLowerCase(Locale.ROOT).trim();

            if (input.equals("back")) return BACK;

            answer = Validation.validateInput(input, questionMaximums.get(question), question);

            if (answer == Validation.INVALID) {
                System.out.println("Value is invalid! Try again.");
            }
        } while (answer == Validation.INVALID);
        
        return answer;
    }

    public ArrayList<String> getQuestions() {
        return questions;
    }

    public ArrayList<Byte> getQuestionMaximums() {
        return questionMaximums;
    }

    public ArrayList<Float> getQuestionWeights() {
        return questionWeights;
    }

    /**
     * @return the answer array
     */
    public byte[] getAnswers() {
        return answers;
    }

    /**
     * @return the number of questions
     */
    public int getQuestionCount() {
        return questions.size();
    }

}

