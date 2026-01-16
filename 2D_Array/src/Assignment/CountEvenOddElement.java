//Problem Statement:
//Count the number of even and odd elements present in a 2D array.

package Assignment;

import java.util.Scanner;

public class CountEvenOddElement {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		//Declare 2D-Array
		int[][] arr = new int[2][2];
		int evenCount = 0;
		int oddCount = 0;
		
		//Initialize
		for(int r=0; r<2; r++) {
			for(int c=0; c<2; c++) {
				arr[r][c] = sc.nextInt();
				
				//Logic
				if(arr[r][c] %2 == 0) {
					 evenCount++;
				}
				else {
					oddCount++;
				}
			}
		}
		//Display Output
		System.out.println("Even : " + evenCount);
		System.out.println("Odd : " + oddCount);
		
		sc.close();
	} 

}
