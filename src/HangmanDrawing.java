public class HangmanDrawing {

    public static void draw(int mistakes){
        System.out.println(" *---*");
        System.out.println(" |   |");
        // ГОЛОВА
        if(mistakes > 0){
            System.out.println(" 0   |");
        }else
            System.out.println("     |");
        if(mistakes > 1){
            if (mistakes > 3)
                System.out.println("/|\\  |");
            else System.out.println(" |   |");
        }else System.out.println("     |");
        if (mistakes > 2){
            if (mistakes > 5)
                System.out.println("/ \\  |");
            else if (mistakes > 4)
                System.out.println("/    |");
            else
                System.out.println("     |");
        } else
            System.out.println("     |");
        System.out.println("     |");
        System.out.println("=====|=====");
    }
}
