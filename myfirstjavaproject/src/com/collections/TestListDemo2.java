package com.collections;

import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;

public class TestListDemo2 {

	public static void main(String[] args) {

		List<String> names = new LinkedList<>();
		
		names.add("Dhoni");
		names.add("Rohit");
		names.add("Kohli");
		names.add("Jadeja");
		names.add("Hardik");
		
		names.add(1,"Raina");
		System.out.println(names);
		names.remove(3);//remove method that takes index
		names.remove("Hardik");//remove method that takes object --> Method overloading !!
		System.out.println(names);
		System.out.println("************");
		
//		List iterator is only for list but iterator is universal !!
		ListIterator<String> litr = names.listIterator();
		
		while(litr.hasNext()) {
			System.out.println(litr.next());
		}
		System.out.println("--------------------");
		while(litr.hasPrevious()) {
			System.out.println(litr.previous());
		}
	}
}
