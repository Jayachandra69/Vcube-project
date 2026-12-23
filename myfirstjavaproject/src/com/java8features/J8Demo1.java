package com.java8features;

//Functional interfaces can contain only one abstract method !!
// -> Lambda expression
//Instead of creating the class and implementing the method we just need to 
//have a functional interface with a lambda expression !! () -> {statement};
//Lambda expressions can only work with the Functional expressions !!
@FunctionalInterface
interface In1{
	public abstract void hello();
}

public class J8Demo1 {

	public static void main(String[] args) {

		In1 i = () -> System.out.println("Welcome to Java 8 Features !!");
		
		i.hello();
	}
}
