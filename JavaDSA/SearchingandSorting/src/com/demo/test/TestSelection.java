package com.demo.test;

import com.demo.sorting.SelectionSortAlgorithm;

public class TestSelection {

	public static void main(String[] args) {
		int[] arr = {7,4,3,5,9,6,8,1};
		SelectionSortAlgorithm.selectionSortAscending(arr);
		System.out.println("Descending orders:");
		SelectionSortAlgorithm.selectionSortDescending(arr);

	}

}
