package Unit_02.Chapter_05.Q_02_05_03;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    int triangle = Integer.parseInt(input.nextLine());

    for (int i = 0; i < triangle; i++) {
        for (int j = triangle; j - i > 0; j--) {
            System.out.printf("%s ", j - i);
        }
        System.out.println(" ");
    }
    }
}