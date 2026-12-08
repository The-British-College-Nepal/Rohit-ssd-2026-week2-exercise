
package counter;

/**
 * WordProcessor implementation of the Counter interface.
 */
public class WordProcessor implements Counter {

    // Step 3: Encapsulated Fallback State
    private String text = "";

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    // Step 2.1: Count words
    @Override
    public int countWords(String sentence) {
        if (sentence.isEmpty()) {
            return 0;
        }

        return sentence.split(" ").length;
    }

    // Step 2.2: Count letters
    @Override
    public int countLetters(String sentence) {
        int letters = 0;

        for (int i = 0; i < sentence.length(); i++) {
            char ch = sentence.charAt(i);

            if (Character.isLetter(ch)) {
                letters++;
            }
        }

        return letters;
    }

    // Step 2.3: Get total length
    @Override
    public int getLength(String sentence) {
        return sentence.length();
    }
}
