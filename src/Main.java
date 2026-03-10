import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a string: ");
        String sentence = scanner.nextLine();

        String result = "";
        int i = 0;

        while (i < sentence.length()) {
            if (sentence.charAt(i) == ' ') {
                result += " ";
                i++;
            } else {
                String word = "";
                while (i < sentence.length() && sentence.charAt(i) != ' ') {
                    word += sentence.charAt(i);
                    i++;
                }

                char firstLetter = word.charAt(0);

                String newWord = firstLetter + word.substring(1).replace(String.valueOf(firstLetter), "");

                result += newWord;
            }
        }

        System.out.println("Результат: " + result);
    }
}