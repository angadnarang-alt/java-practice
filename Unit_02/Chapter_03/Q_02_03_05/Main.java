package Unit_02.Chapter_03.Q_02_03_05;

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int timer = Integer.parseInt(input.nextLine());
        for (int i = timer; timer > 0; timer--){
            System.out.println(i);
            i--;
        } input.close();
    System.out.println("Lift off! We have lift off! Good luck Luna!");
    
    }
}