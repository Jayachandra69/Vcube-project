package com.Snippets;

public class Test06 {

	public static void main(String[] args) {

		for(int i=1;i<=4;i++) {
			for(int j=1;j<=i;j++) {

				if(i + j == 4) {
					continue;
				}
				System.out.println(j);
		}
			System.out.println();
	  }
   }
}
