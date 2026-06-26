package com.Dipasha;

import java.util.Stack;

public class StackDemo {
	public static void main(String[] args) {
		Stack<String> books = new Stack<String>();
		books.push("Java");
		books.push("Python");
		books.push("C++");
		System.out.println(books);
		
		System.out.println("Top book :" + books.peek());
		System.out.println("Removed book :" + books.pop());
		System.out.println("Removed book :" + books.pop());
		System.out.println("Remaining books :" + books);
		
		
	}

}
