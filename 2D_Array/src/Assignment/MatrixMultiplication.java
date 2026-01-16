//Problem Statement:
//Multiply two matrices if possible and print the resulting matrix.

package Assignment;

import java.util.Scanner;

public class MatrixMultiplication {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		//Declare 2D-Array .
		int[][] A = { {1,2},{3,4} };
		int[][] B = { {5,6},{7,8} };
		int[][] result = new int[2][2];
		
		//logic
		for(int r=0; r<2; r++) {
			for (int c=0; c<2; c++) {
				result[r][c] = 0;
				for(int k=0; k<2; k++) {
					result[r][c] += A[r][k] * B[k][c];
				}
				System.out.print(result[r][c] + " ");	
		}
		System.out.println();
		}
		sc.close();
   }
}
