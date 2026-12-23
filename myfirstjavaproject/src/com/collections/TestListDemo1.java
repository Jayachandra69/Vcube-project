package com.collections;

import java.util.ArrayList;
import java.util.List;

public class TestListDemo1 {

	public static void main(String[] args) {

		List<Integer> num = new ArrayList<>();
		num.add(10);
		num.add(11);
		num.add(12);
		num.add(13);
		num.add(15);
		
		num.add(1 ,2);
		num.set(3, 30);
//		num.remove(6);//IndexOutOfBoundsException
		num.remove(num.indexOf(13));
		
		System.out.println(num.remove(4));
		System.out.println(num);
	}
}
