import java.util.Scanner;

public class test {
    String[] letters1 = { "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z" };

public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);


    System.out.println("Enter a String: ");
    String text = scanner.nextLine();

    text = text.toUpperCase();

    int[] letters = new int[26];

    for(int i = 0; i < text.length(); i++) {
    char c = text.charAt(i);
    int n = (int)c;
        if (c < 65 || c > 90) {
            continue;
        }
        else if (c >= 65 && c <= 90) {
            n = c - 65;
            letters[n]++;

            
        }

    }

    for (int i = 0; i < 26; i++) {
        char letter = (char) ('A' + i);
        System.out.println(letter + ": " + letters[i]);
    }

}

}

