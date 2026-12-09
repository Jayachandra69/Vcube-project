package com.collections;

import java.util.Collection;
import java.util.LinkedList;

public class CollectionsDemo3 {

	public static void main(String[] args) {
		
		Collection<String> names = new LinkedList<>();
		
//		names.add("Spring Boot");
		
		if(names.isEmpty()) {
			names.add("java");
			names.add("react");
		}
		
		System.out.println(names);
		
		Collection<String> c5 = new LinkedList<>();
		c5.add("cat");
		System.out.println(c5.hashCode());
		
		Collection<Character> c3 = new LinkedList<>();
		c3.add('A');
		c3.add('B');
		
		Collection<Character> c4 = new LinkedList<>();
		c4.add('a');
		c4.add('b');
		System.out.println(c3.hashCode());
		System.out.println(c4.hashCode());
		System.out.println(c3.equals(c4));

		Collection<Integer> c1 = new LinkedList<>();
		c1.add(20);
		c1.add(10);
		System.out.println(c1.hashCode());
		System.out.println(c1);
		
		Collection<Integer> c2 = new LinkedList<>();
		c2.add(10);
		c2.add(20);
		
		System.out.println(c2);
		System.out.println(c2.hashCode());
		System.out.println(c1.equals(c2));
	}

}
