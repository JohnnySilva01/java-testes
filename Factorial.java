import java.util.Scanner;

public class Factorial {
    public static void main(String[] arg) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("factorial:");

        int num = scanner.nextInt();
        int fact = 1;
        for(int i = 1; i <= num; i++){
            fact = fact * i;
        }
        System.out.println("the factorial velue of " + num + " is: " + fact);

        scanner.close();
    }
}