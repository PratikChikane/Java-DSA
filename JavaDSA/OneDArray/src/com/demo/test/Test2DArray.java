package com.demo.test;

import com.demo.arrays.My2DArray;

public class Test2DArray {
	public static void main(String[] args) {
		My2DArray ob = new My2DArray();
		ob.acceptData();
		ob.displayData();
		// Row-wise sum
        int[] rowSums = ob.findSumRowWise();
        System.out.println("Row-wise sums:");
        for (int i = 0; i < rowSums.length; i++) {
            System.out.println("Row " + i + ": " + rowSums[i]);
        }

        // Column-wise sum
        int[] colSums = ob.findSumColWise();
        System.out.println("Column-wise sums:");
        for (int i = 0; i < colSums.length; i++) {
            System.out.println("Column " + i + ": " + colSums[i]);
        }
		
      //row rotation
      	ob.rowRotation(true, 1);
      	ob.displayData();
      	ob.rowRotation(false, 1);
      	ob.displayData();
        
        ob.columnRotation(true, 2);
		ob.displayData();
		ob.columnRotation(false, 1);
		ob.displayData();
		
		//transpose of matrix
		int[][] arr=ob.transpose();
		displayarray(arr);
				
		//check for symmetric
		if(ob.isSysmmetric()) {
			System.out.println("symmetric matrix");
			}
		else {
			System.out.println("not symmetric matrix");
			}
				
				//check for identity
				if(ob.isIdentity()) {
					System.out.println("Identity matrix");
				}else {
					System.out.println("not Identity matrix");
				}
		
	}
	private static void displayarray(int[][] arr) {
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr[0].length;j++) {
				System.out.print(arr[i][j]+"\t");
			}
			System.out.println();
		}
		
	}
}
