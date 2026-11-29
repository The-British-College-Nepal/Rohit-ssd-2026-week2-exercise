package counter;

/**
 * Step 1: Complete the Counter interface contract.
 *
 * An interface defines a set of operations that classes must provide.
 * Methods declared in an interface have no body and are implicitly public and abstract.
 *
 * Your tasks in Step 1:
 * 1. Declare the method to count words in a sentence.
 * 2. Declare the method to count letters in a sentence.
 * 3. Declare the method to get total sentence length.
 * 4. Add informative Javadoc comments to each method.
 */
public interface Counter {

    /**
     * Counts the number of words in the given sentence.
     *
     * @param sentence the input string to analyze
     * @return the total number of words in the sentence
     */
    int countWords(String sentence);

    /**
     * Counts the total number of alphabetic letters in the given sentence.
     *
     * @param sentence the input string to analyze
     * @return the total number of alphabetic letters in the sentence
     */
    int countLetters(String sentence);

    /**
     * Calculates the total character length of the given sentence,
     * including spaces.
     *
     * @param sentence the input string to analyze
     * @return the total number of characters in the sentence
     */
    int getLength(String sentence);

}