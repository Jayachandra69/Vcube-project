package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class CollectionsDemo2 {

	public static void main(String[] args) {

		System.out.println("Main Method Started !!");
		Collection<String> boys = new ArrayList<>();
		boys.add("Jayachandra");
		boys.add("Jyothish");
		boys.add("Jayanth");
		boys.add("Sudheer");
		boys.add("Nani");
		boys.add(null);
		boys.add(null);
		boys.add(null);
		
		Collection<String> girls = new ArrayList<>();
		girls.add("Akshitha");
		girls.add("Jaya lakshmi");
		girls.add("Parvathi");
		girls.add("Deekshitha");
		girls.add("Nikila");
		girls.add(null);
		girls.add(null);
		girls.add(null);
		
		System.out.println(boys);
		System.out.println(girls);
		System.out.println("--------------------------------");
		
		Collection<String> students = new ArrayList<>();
		students.addAll(boys);
		students.addAll(girls);
		System.out.println(students);
//		clear - Removes all of the Elements from this collection(optional) !!
		boys.clear();
		System.out.println(students.contains("Nani"));
	}
}
