package utils.input;

import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class MyScanner implements InputReader {
    private Scanner scanner;
    private List<Character> turnOptions;

    public MyScanner() {
        this.scanner = new Scanner(System.in);
        //char[] option = new char[] {'a', 's', 'd', 'w', 'e', 'q'};
        String myString = "asdweq";
        turnOptions = myString.chars().mapToObj(c -> (char) c).collect(Collectors.toList());
    }

    @Override
    public char inputTurn() {
        char inputChar = ' ';
        do {
            inputChar = scanner.next().charAt(0);
        } while (!turnOptions.contains(inputChar));

        return inputChar;
    }

    @Override
    public int inputNumberInRange(int from, int to) {
        int input = -1;
        do {
            if (scanner.hasNextInt())
                input = scanner.nextInt();
            else
                scanner.next(); // Clear the invalid input
        } while (input < from || input > to);

        return input;
    }
}
