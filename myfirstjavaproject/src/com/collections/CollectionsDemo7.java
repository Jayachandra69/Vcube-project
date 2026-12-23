package com.collections;

import java.util.ArrayList;
import java.util.List;

public class CollectionsDemo7 {

	public static void main(String[] args) {

		System.out.println("Main Method Started !!");
		List<Integer> num = new ArrayList<>();
		System.out.println(num.size());//0
		num.add(1);//1
		num.add(2);//1 2
		num.add(3);//1 2 3
		num.add(1,10);//1 10 2 3
		num.add(4,100);//1 10 2 3 100
		num.add(6,200);///IndexOutOfBoundsException
		num.add(3,300);
		System.out.println(num);
	}
}
