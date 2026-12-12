package com.StringHandling;

import java.util.Scanner;
//Reverse A String 3rd method --> Using toCharArray() method
public class TestStr_11 {


	    public static void main(String[] args) {

	    System.out.println("Main Method Started !!");

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter A String :");

        String s = sc.next();

        char[] arr = s.toCharArray();

        String rev = "";

        for(int i = arr.length - 1; i >= 0; i--) {

            rev = rev + arr[i];

        }

        System.out.println("Reverse String is : " + rev);
        sc.close();
	  }
}
