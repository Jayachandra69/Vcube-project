package com.DSA;
//             TWO POINTER SUM !!
public class TestDsa_15 {

	public static void main(String[] args) {

		int arr [] = {1, 5, 16, 3, 4, 9, 19, 17};
		
		int target = 10;
		
		int start = 0;
		int end = arr.length-1;
		
		boolean status = false;
		
		while(start < end ) {
			
			int sum = arr[start] + arr[end];
			
			if(sum == target) {
				System.out.println("Pair Found at : "+ start + " & " + end);
				status = true;
				start++;
				end--;
				
			}else if(sum < target){
				start++;
				
			}else {
				end--;
			}	
		}
		if(!status) {
			System.out.println("Pair not found !!");
		}
	}
}
