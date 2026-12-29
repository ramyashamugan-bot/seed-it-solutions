/**
 * Problem: Q0.174 - Find Maximum Digit in a Number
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
        String n=sc.next();
        char max ='0';
      for(int i=0;i<n.length();i++){
        if(n.charAt(i)>max){
          max=n.charAt(i);
        }
      }
      System.out.println(max);
    }
}
