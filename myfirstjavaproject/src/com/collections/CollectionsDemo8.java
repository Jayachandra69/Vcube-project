package com.collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
// How many ways we can get the elements from the list interface ??
public class CollectionsDemo8 {

	public static void main(String[] args) {
		
		List<Integer> num = new ArrayList<>();
		num.add(1);//1
		num.add(2);//1 2
		num.add(3);//1 2 3
		num.add(1,10);//1 10 2 3
		num.add(4,100);//1 10 2 3 100
		num.add(3,300);
		
		System.out.println(num);
		System.out.println(num.get(5));
		
//		For loop !!
		for(int i=0;i<num.size();i++) {
			System.out.println(num.get(i));
		}
		System.out.println("*********************");
//		For each loop !!
		for(int n :num) {
			System.out.println(n);
		}
		System.out.println("----------------------");
//		Iterator !!
		Iterator<Integer> itr = num.iterator();
		
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
	}
}
