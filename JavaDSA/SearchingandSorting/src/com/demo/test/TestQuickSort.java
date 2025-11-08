package com.demo.test;

import com.demo.sorting.QuickSortAlgorithm;

public class TestQuickSort {

	public static void main(String[] args) {
		int[] arr= {2,9,7,1,5,4,6,3,10};
		QuickSortAlgorithm.quickSort(arr, 0, arr.length-1);

	}

}
