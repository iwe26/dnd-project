import control.game.Game;
import utils.input.MyScanner;
import utils.generators.RandomGenerator;
import view.CLI;
import view.View;

public class Main {
    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Usage: java -jar <name>.jar <levels directory>");
            return;
        }

        try {
            String directory = args[0];
            View cli = new CLI();

            Game game = new Game(directory);
            game.setupGame(new RandomGenerator(), cli.getCallback(), new MyScanner());
            game.selectPlayer();

            if (game.run())
                cli.display("You Won!");
            else
                cli.display("Game Over");
        }
        catch (Exception e) {
            System.out.println(e);
        }
    }
}