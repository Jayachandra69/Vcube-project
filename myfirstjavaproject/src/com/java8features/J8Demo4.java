package com.java8features;

interface In3{
	int sqrt(int i);
}
public class J8Demo4 {

	public static void main(String[] args) {
//		We can write in either way !!
		In3 i1 = a -> a*a;
		System.out.println(i1.sqrt(10));
		
		System.out.println("****************");
		
		In3 i= (a) -> {
			int sqr = a * a;
			return sqr;
		};
		System.out.println(i.sqrt(10));
	}
}
