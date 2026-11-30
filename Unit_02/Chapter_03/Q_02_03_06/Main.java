package Unit_02.Chapter_03.Q_02_03_06;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {

    Scanner input = new Scanner(System.in);
    String phrase = input.nextLine();
    String letter = input.nextLine();
    int count = 0;
    int first = 0;
    int third = 0;

        for (int i = 0; i <= phrase.length() - letter.length(); i++) {
            String find = phrase.substring(i, i + letter.length());
            if (find.equals(letter)) {
                count++;
                if (count == 1) {
                    first = i;
                } else if (count == 3) {
                    third = i;
                }
            }

        }
    System.out.printf("First occurrence: %s", first);
    System.out.printf("\nThird occurrence: %s", third);
    }
}