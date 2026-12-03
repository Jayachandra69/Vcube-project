package com.Snippets;

public class Test04 {

	public static void main(String[] args) {

		int arr[] = {10,20,30,40,50};
		
		for(int i=0;i<arr.length;i++){
			arr[i] = arr[i] + i;
		}
		for(int x : arr) {
			System.out.print(x+ " ");
		}
	}

}
