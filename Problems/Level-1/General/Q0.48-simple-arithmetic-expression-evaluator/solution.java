/**
 * Problem: Q0.48 - Simple Arithmetic Expression Evaluator
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-18
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
      char op = sc.next().charAt(0);
      int b= sc.nextInt();
      if (op == '+')
        System.out.println(a+b);
        else if (op == '-')
        System.out.println(a-b);
      else if(op == '*')
      System.out.println(a*b);
      else if(op == '/')
        System.out.println(a/b);
    }
}
