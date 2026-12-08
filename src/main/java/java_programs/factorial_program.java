package java_programs;

import java.util.Scanner;

public class factorial_program {
    public static void main(String[] args) {

        int fact = 1;
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            fact = fact * i;
        }

        System.out.println("Factorial = " + fact);

        sc.close();
    }
}
