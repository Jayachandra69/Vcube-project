package com.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class CollectionsDemo4 {

	public static void main(String[] args) {

		System.out.println("Main Method Started !!");
		Collection<String> boys = new ArrayList<>();
		boys.add("Jayachandra");
		boys.add("Jyothish");
		boys.add("Jayanth");
		boys.add("Sudheer");
		boys.add("Nani");
		
		Iterator<String> itr = boys.iterator();

		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
		System.out.println("--------------------------");
//		For each loop !!
		for(String b:boys) {
			System.out.println(b);
		}
		System.out.println("-------------------------");
	}
}
