//Problem Statement:
//Check whether a given square matrix is an Identity Matrix.

package Assignment;

import java.util.Scanner;

public class CheckIdentityMatrix {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		//Declare 2D-array
		int[][] arr = new int[3][3];
		
		//Initialize
		// Read matrix elements
        for (int r=0; r<3; r++) {
            for (int c=0; c<3; c++) {
                arr[r][c] = sc.nextInt();
            }
        }

        boolean isIdentityMatrix = true;

        // Check identity matrix conditions
        for (int r=0; r<3; r++) {
            for (int c=0; c<3; c++) {
                if (r==c && arr[r][c] != 1) {
                    isIdentityMatrix = false;
                    break;
                }
                if (r!=c && arr[r][c] != 0) {
                    isIdentityMatrix = false;
                    break;
                }
            }
        }

        // Output result
        if (isIdentityMatrix) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }

        sc.close();
				
	}

}
