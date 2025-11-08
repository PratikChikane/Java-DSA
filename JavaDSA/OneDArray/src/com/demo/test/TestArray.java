package com.demo.test;

import java.util.stream.IntStream;

import com.demo.arrays.MyArray;

public class TestArray {

	public static void main(String[] args) {
		
		MyArray ob = new MyArray();
		System.out.println("capacity: "+ ob.getCapacity());
		System.out.println("size:"+ ob.getSize());
		ob.add(4);
		ob.add(8);
		System.out.println(ob);
		ob.add(1, 0);
		System.out.println(ob);
		System.out.println("size:"+ ob.getSize());
		System.out.println("value at index: "+ob.searchByValue(4));
		ob.deleteByPos(1);
		System.out.println(ob);
		ob.deletByValue(8);
		System.out.println(ob);
		ob.add(5);
		ob.add(7);
		ob.add(9);
		System.out.println(ob);
		ob.rotateArray(true, 3);
		System.out.println(ob);
		
		ob.reverseArray(true);
		System.out.println(ob);
		int[] arr1=ob.exchangeIndexValue();
//		IntStream.of(arr1).forEach(e->System.out.print(e+","));
		
		System.out.println(ob.sumOfArray());
	}
}

