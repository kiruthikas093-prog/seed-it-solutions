/**
 * Problem: Q0.181 - Check Palindrome Number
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
      long reverse=0;
      while(temp >0 )
        {
          reverse=(reverse*10)+(temp%10);
          temp=temp/10;
        }
      if(number==reverse)
      {
        System.out.println("Yes");
      }
      else
      {
        System.out.println("No");
      }
    }
}
