public class Word {
    private String actualWord;
    private boolean[] guessedLetters;

    public Word(String actualWord){
        this.actualWord = actualWord.toLowerCase();
        guessedLetters = new boolean[actualWord.length()];
    }

    public boolean checkLetter(char letter){
        boolean found = false;
        for (int i = 0; i < actualWord.length(); i++) {
            if(actualWord.charAt(i) == letter){
                guessedLetters[i] = true;
                found = true;
            }
        }
        return found;
    }
    public boolean isFullyGuessed(){
        byte count = 0;

        for(boolean letters : guessedLetters){
            if (letters == true) count++;
        }
        return count == guessedLetters.length;
    }

    public String getCurrentState(){
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < actualWord.length(); i++) {
            if(guessedLetters[i])
                result.append(actualWord.charAt(i));
            else
                result.append("_");
        }
        return result.toString();
    }

    public String getActualWord() {
        return actualWord;
    }
}