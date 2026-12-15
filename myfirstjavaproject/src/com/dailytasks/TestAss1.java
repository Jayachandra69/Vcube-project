package com.dailytasks;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class TestAss1 {

	public static void main(String[] args) {

		System.out.println("Main Method Started !!");
		
		ArrayList<Integer> l1 = new ArrayList<>(Arrays.asList(1,3,5));
		ArrayList<Integer> l2 = new ArrayList<>(Arrays.asList(2,4,6));
		
		ArrayList<Integer> merged= new ArrayList<>();
		
		merged.addAll(l1);
		merged.addAll(l2);
		
		Collections.sort(merged);
		System.out.println("Merged and sorted list of two lists : " + merged);
	}
}
