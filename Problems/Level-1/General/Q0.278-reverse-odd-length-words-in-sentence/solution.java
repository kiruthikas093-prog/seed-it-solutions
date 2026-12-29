/**
 * Problem: Q0.278 - Reverse Odd Length Words in Sentence
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-29
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str=sc.nextLine();
      String a[]=str.split(" ");
      for(int i = 0;i<a.length;i++)
        {
        if(a[i].length()%2!=0)
        {
          for(int j=a[i].length()-1;j>=0;j--){
            System.out.print(a[i].charAt(j));
        }
        }else{
        System.out.print(a[i]);
        }
        System.out.print(" ");
    }
    }
}
