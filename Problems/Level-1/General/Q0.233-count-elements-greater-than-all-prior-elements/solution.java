/**
 * Problem: Q0.233 - Count Elements Greater Than All Prior Elements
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
        int n=sc.nextInt();
      int max= sc.nextInt();
      int count=1;
      for(int i=1;i<n;i++)
        {
          int a=sc.nextInt();
          if(a>max)
          { 
            count++;
            max=a;
          }
        }
      System.out.print(count);
    }
}
