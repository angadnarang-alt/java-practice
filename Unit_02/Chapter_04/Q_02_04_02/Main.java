package Unit_02.Chapter_04.Q_02_04_02;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int dart1 = 0;
        int dart2 = 0;
        int dart3 = 0;
        int dartTotal = 0;
        int total = 0;
        int turns = 0;

        while (dartTotal != 180) {
            dart1 = Integer.parseInt(input.nextLine());
            dart2 = Integer.parseInt(input.nextLine());
            dart3 = Integer.parseInt(input.nextLine());
            dartTotal = dart1 + dart2 + dart3;
            total = total + dartTotal;
            turns++;
        }
        if (turns == 1) {
            System.out.println("It took 1 turn to hit 180.");
        } else {
            System.out.printf("It took %s turns to hit 180.\n", turns);
        } input.close();
        System.out.printf("Total points thrown: %s", total);
    }
}