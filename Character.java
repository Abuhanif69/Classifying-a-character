import java.util.Scanner;

public class Character {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a character: ");
        char ch = input.next().charAt(0);

        if (!Character.isLetter(ch)) {
            System.out.println(ch + " is NOT a letter");
        } else {
            switch (ch) {
                case 'a':
                case 'A':
                case 'e':
                case 'E':
                case 'i':
                case 'I':
                case 'o':
                case 'O':
                case 'u':
                case 'U':
                    System.out.println(ch + " is a VOWEL");
                    break;
                default:
                    System.out.println(ch + " is a CONSONANT");
            }
        }

        input.close();
    }
}