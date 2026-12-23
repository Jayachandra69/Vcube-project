package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class CollectionsDemo6 {

	public static void main(String[] args) {

		Collection<String> fruits = new ArrayList<>();
		fruits.add("Banana");
		fruits.add("Mango");
		fruits.add("Orange");
		fruits.add("Papaya");
		fruits.add("Guava");
		fruits.add("Pomogranate");
	    System.out.println(fruits);
	    System.out.println(fruits.size());//Returns the number of elements in this collection.
	    
//	    Converting collection to Array !!
	    Object [] fruitsarray = fruits.toArray();
	    for(Object obj :fruitsarray) {
	    	System.out.println(obj);
	    }
		System.out.println("---------------");
		Collection<String> vegetables= new ArrayList<>();
		vegetables.add("Tomato");
		vegetables.add("Potato");
		vegetables.add("Onion");
		vegetables.add("Beetroot");
		vegetables.add("carrot");
		vegetables.add("Banana");
		System.out.println(vegetables);
		
//		Converting collections into String Array !!
		
		String[] s =vegetables.toArray(new String[0]);
		
		for(String arr : s) {
			System.out.println(arr);
		}
		System.out.println("*****************");
		fruits.retainAll(vegetables);
		System.out.println(fruits);
	}
}
