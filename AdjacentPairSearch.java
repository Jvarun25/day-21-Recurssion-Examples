package com.codegnan.oopexample;
import java.util.Scanner;
public class AdjacentPairSearch {
    static boolean hasPairSum(int arr[], int n, int target) {
        if (n < 2)
            return false;
        if (arr[n - 1] + arr[n - 2] == target)
            return true;
        return hasPairSum(arr, n - 1, target);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); 
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int target = sc.nextInt(); 
        sc.close();
        boolean result = hasPairSum(arr, n, target);
        if (result)
            System.out.println("found");
        else
            System.out.println("not found");
    }
}
