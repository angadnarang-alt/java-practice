package Unit_02.Chapter_05.Q_02_05_01;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int height = Integer.parseInt(input.nextLine());
        int width = Integer.parseInt(input.nextLine());

        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++){
                System.out.print("*");
            }
            System.out.println(" ");
        }
    }
}