package com.practice.basics;

public class Construters {
	//
	static String name;
	static int age;

	public Construters(String name, int age) {
		this.name = name;
		this.age = age;
	}

	public static void printdata() {
		System.out.println("my name is" + name + "age" + " " + age);
	}

	public static void main(String args[]) {
		// here the default constructer is created
		Construters resultobj = new Construters("rahmath", 24);
		resultobj.printdata();

	}

}
