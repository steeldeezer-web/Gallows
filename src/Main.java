import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        while (true){
            System.out.println("Выберите: ");
            System.out.println("1: начать игру");
            System.out.println("2: Покинуть игру");
            int choice = getIndex(reader);
            if(choice == 1){
                Player player = new Player();
                Dictionary dictionary = new Dictionary();
                Word word = new Word(dictionary.getRandomWord());
                Game game = new Game(word, player);
                while (!game.isGameOver()){
                    System.out.println("********************************");
                    System.out.print("Введите букву: ");
                    game.playTurne(userInput(reader));
                    System.out.println("********************************");
                    System.out.println("Продолжить игру?");
                    System.out.println("1 - ДА / 2- НЕТ");
                    if (getIndex(reader) == 1){
                        continue ;

                    } else{

                        System.out.println("ИГРА ЗАКОНЧЕНА!");
                        game.printStatus();
                        System.out.println("ЗАГАДАННОЕ СЛОВО: " + word.getActualWord());
                        break ;
                    }

                }
                System.out.println("ИГРА ЗАКОНЧЕНА!");
                game.printStatus();
                System.out.println("ЗАГАДАННОЕ СЛОВО: " + word.getActualWord());
            } else if (choice == 2) {
                System.out.println("ИГРА ЗАКРЫТА!");
                break;

            } else {
                System.out.println("Введено не корректное значение, повторите.");
                continue;
            }
        }
    }





    public static char userInput(BufferedReader reader){
        char ch;
        while (true){
            try {
                String input = reader.readLine();
                if (input == null || input.trim().isEmpty()){
                    continue;
                }else if (input.length() == 1){
                     ch = input.charAt(0);
                    System.out.println("Введена буква: " + ch);
                    return ch;
                } else {
                    System.out.println("Введена пустая строка или введено более 1 символа");
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public static int getIndex(BufferedReader reader){
        int index =-1;
        while (true){
            try {
                String userIn = reader.readLine();
                if(userIn == null ||userIn.trim().isEmpty() || userIn.matches("[^\\d]+")){
                    continue;
                } else if((Integer.parseInt(userIn) > 0) && (Integer.parseInt(userIn) < 4))
                    index = Integer.parseInt(userIn);
                    break;


            }catch (IOException e) {
                e.printStackTrace();
            }
        }
        return index;
    }
}