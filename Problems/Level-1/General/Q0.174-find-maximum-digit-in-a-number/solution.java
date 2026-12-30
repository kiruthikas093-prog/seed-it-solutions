/**
 * Problem: Q0.174 - Find Maximum Digit in a Number
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-30
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s= sc.next();
        char max=0;
      for(int i=0;i<s.length();i++)
        {
          if(s.charAt(i)>max)
          {
            max=s.charAt(i);
          }
        }
      System.out.println(max);
    }
}
