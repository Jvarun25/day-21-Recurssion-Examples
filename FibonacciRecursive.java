package com.codegnan.oopexample;
import java.util.Scanner;
public class FibonacciRecursive {
        static long fibonacci(int n) {
        if (n == 0)
            return 0;
        else if (n == 1)
            return 1;
        else
            return fibonacci(n - 1) + fibonacci(n - 2);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();  
        sc.close();
        System.out.println(fibonacci(n));
    }
}
