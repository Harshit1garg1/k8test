package com.wip;
 
public class NewMain {
	
	public int add(int... number) {
		int result=0;
		for(int i : number) {
			result = result +i;
		}		
		return result;
	}
	
	public int multiply(int a, int b) {
		return a*b;
	}
	
	public static void main(String[] args) {
		System.out.println("Java in kubernetes --k********8 Jenkins ADDED with Maven Project!!!");
	}
 
}