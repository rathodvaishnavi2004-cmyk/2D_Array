//Problem Statement:
//Find the largest element from each row of a matrix.

package Assignment;

import java.util.Scanner;

public class LargestElementInEachRow {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		//Declare 2D-array
		int[][] arr = new int[3][3];
		
		//Initialize
		for(int r=0; r<3; r++) {
			for(int c=0; c<3; c++) {
				arr[r][c] = sc.nextInt();
			}
		}		
				//Logic
				for(int r=0; r<3; r++) {
					int max = arr[r][0];
					for(int c=0; c<3; c++) {
						if(arr[r][c] > max) {
							max = arr[r][c];
						}	
					}
				System.out.print(max + " ");
				}
				sc.close();
			}
	}


