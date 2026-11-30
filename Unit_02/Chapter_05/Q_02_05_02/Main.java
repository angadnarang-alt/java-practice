package Unit_02.Chapter_05.Q_02_05_02;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int multi = Integer.parseInt(input.nextLine());
        for (int i = 1; i <= multi; i++) {
            for (int j = 1; j <= multi; j++){
                System.out.printf("%s ", j * i);
            }
            System.out.println(" ");
        } input.close();
            
    }
}
