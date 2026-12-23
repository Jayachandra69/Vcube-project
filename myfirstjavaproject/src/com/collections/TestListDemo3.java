package com.collections;

import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;

public class TestListDemo3 {

	public static void main(String[] args) {

List<String> names = new LinkedList<>();
		
		names.add("Jayachandra");
		names.add("nani");
		names.add("sudheer");
		names.add("prudhvi");
		names.add("Deepu");
		names.add("Tanishq");
		names.add("Balaji");
		names.add("Rosy");
		names.add("Nikki");
		names.add("venny");
		
		System.out.println(names);
		
		List<String> subNames =names.subList(2, 7);
		System.out.println(subNames);
		subNames.add("chinnu");
		System.out.println("-------------------");
		System.out.println(names);
		System.out.println(subNames);
		
		System.out.println("********************");
		names.sort(Comparator.reverseOrder());
		System.out.println(names);
		System.out.println("********************");
		names.sort(Comparator.naturalOrder());
		System.out.println(names);
	}
}
