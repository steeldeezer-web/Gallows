import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Player {
    private Set<Character> guessedLetters = new HashSet<>();
    private int mistakesCount = 0;
    private static final int MAX_MISTAKES = 6;

    public boolean guessLetter(char letter, Word word) {
        if (guessedLetters.contains(letter)) {
            System.out.println("Буква '" + letter + "' уже была указана ранее.");
            return false;
        } else {
            guessedLetters.add(letter);
            if (word.checkLetter(letter)) {
                return true;
            } else {
                mistakesCount++;
                return false;
            }
        }
    }
    public boolean hasLost(){//true, если ошибок больше maxMistakes.
        return mistakesCount >= MAX_MISTAKES;
    }

    public Set<Character> getGuessedLetters() {// получить все угаданные буквы.
        return guessedLetters;
    }

    public int getMistakesCount() {
        return mistakesCount;
    }

    public int getMAX_MISTAKES() {
        return MAX_MISTAKES;
    }
}
