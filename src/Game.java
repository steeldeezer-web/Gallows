public class Game {

    private Word currentWord;
    private Player player;
    private boolean isGameOver;

    public Game(Word currentWord, Player player){
        this.currentWord = currentWord;
        this.player = player;
        this.isGameOver = false;
    }
    public void playTurne(char letter){
        if(player.guessLetter(letter,currentWord)){
            System.out.println("Символ верный");
            this.printStatus();
        }else {
            System.out.println("Символ ошибочный");
            this.printStatus();
        }
    }
    public boolean isWon(){
        return currentWord.isFullyGuessed();
    }

    public boolean isGameOver() {
        if(player.hasLost()){
            isGameOver = true;
        } else if(isWon()){
            isGameOver = true;
        }
        return isGameOver;
    }
    public void printStatus(){
        System.out.println("РЕЗУЛЬТАТ:");
        System.out.println(currentWord.getCurrentState());
        System.out.println("КОЛЛИЧЕСТВО ОШИБОК: " + player.getMistakesCount());
        HangmanDrawing.draw(player.getMistakesCount());
    }
}
