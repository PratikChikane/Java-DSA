package com.demo.test;

import com.demo.sorting.InsertionSortAlgorithm;

public class TestInsertion {

	public static void main(String[] args) {
		
		int[] arr= {2,1,5,8,3,4,6,7};
		InsertionSortAlgorithm.insertionSortAscending(arr);
		System.out.println("descending:\n");
		InsertionSortAlgorithm.insertionSortDescending(arr);

	}

}
