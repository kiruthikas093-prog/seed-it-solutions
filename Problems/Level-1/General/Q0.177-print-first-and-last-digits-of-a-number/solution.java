/**
 * Problem: Q0.177 - Print First and Last Digits of a Number
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-25
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long number=sc.nextLong();
      long temp=number;
      long last = number%10;
      while(temp>=10)
        {
          temp=temp/10;
        }
      System.out.println(temp+" "+last);
    }
}
