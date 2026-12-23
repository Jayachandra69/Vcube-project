package com.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
// Iterator vs for each loop which is the best ??
// Removing the element while iterating using itr.remove(); -- In for each loop we can't do it !!
public class CollectionsDemo5 {

	public static void main(String[] args) {

		Collection<Integer> c = new ArrayList<>();
		c.add(10);
		c.add(20);
		c.add(30);
		c.add(40);
		
		Collection<Integer> c1 = new ArrayList<>();
		c1.add(11);
		c1.add(12);
		c1.add(13);
		c1.add(14);
		c1.add(15);
		
		Collection<Integer> c2 = new ArrayList<>();
		
		c2.addAll(c);
		c2.addAll(c1);
//		c2.removeAll(c1);
//		c2.clear();
		System.out.println(c2.remove(11));
		System.out.println(c2);
		
		
		System.out.println("***************************");
		Iterator<Integer> itr = c.iterator();
		
		while(itr.hasNext()) {
			Integer i =itr.next();
			if(i == 20) {
				itr.remove();
			}
		}
		System.out.println(c);
	}
}
