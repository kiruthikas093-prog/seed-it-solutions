/**
 * Problem: Q0.268 - Swap First and Last Words in Sentence
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-24
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s=sc.nextLine();
      String a[]=s.split(" ");
      int size=a.length;
      int left=0;
      int right=size-1;
      String temp=a[left];
      a[left]=a[right];
      a[right]=temp;
      for(int i=0;i<size;i++)
        {
          System.out.print(a[i] + " ");
          if(i<size-1)
          {
            System.out.print("");
          }
        }
      
    }
}
