package com.demo.test;

import java.util.Scanner;

import com.demo.search.SearchingService;

public class TestSearch {
	public static void main(String[] args) {
		int[] arr = {10,5,4,7,8,3,2,15};
		
		int pos= SearchingService.SequentialSearch(arr,15); 
		
		if(pos!=-1) {
			System.out.println("Value found at index : "+pos);
		}else {
			System.out.println("not found");
		}
		
		int[] arr1= {12,13,16,23,27,45,56,58,62,65,70};
		int pos1 = SearchingService.binarySearchNonRecursive(arr1,56);
		if(pos1!=-1) {
			System.out.println("Value found at index: "+pos1);
		}else {
			System.out.println("Not found");
		}
		
		pos=SearchingService.binarySearchRecursive(arr1,16,0,10);
		if(pos!=-1) {
			System.out.println("binary search number found at position : "+pos);
		}else {
			System.out.println("binary search number not found");
		}
	}
	

}
