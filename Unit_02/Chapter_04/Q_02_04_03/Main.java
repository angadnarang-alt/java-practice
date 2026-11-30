package Unit_02.Chapter_04.Q_02_04_03;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    int darts = 0;
    int dartx = 0;
    int darty = 0;
    int distance = 11; 

    while (distance > 10){
        dartx = input.nextInt();
        darty = input.nextInt();
        distance = Math.abs(dartx) + Math.abs(darty);
        darts++;
    } input.close();
    System.out.printf("Darts thrown: %s\n", darts);
    System.out.printf("Bullseye distance: %s", distance);
    }
}