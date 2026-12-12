package com.StringHandling;

import java.util.Scanner;

// Reverse a String 2nd Method--> Using charAt() with backward loop
public class TestStr_10 {
	
	    public static void main(String[] args) {

	    System.out.println("Main Method Started !!");

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter A String :");

        String s = sc.next();
        String rev = "";

        for(int i = s.length() - 1; i >= 0; i--) {

            rev = rev + s.charAt(i);

        }

        System.out.println("Reverse String is : " + rev);
        sc.close();
    }
}
