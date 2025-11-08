package com.demo.test;

import java.util.stream.IntStream;

import com.demo.sorting.BubbleSortingAlgorithm;

public class TestBubbleSort {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] arr = {21,2,5,1,7,8,10,3};
		
//		BubbleSortingAlgorithm.BubbleSort(arr);
//		BubbleSortingAlgorithm.bubbleSortImproved(arr);
		BubbleSortingAlgorithm.bubbleSortImprovedDescending(arr);
		IntStream.of(arr).forEach(e->System.out.println(e+"\t"));
	}

}
