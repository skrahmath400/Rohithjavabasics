package com.practice.basics;

public class Myntra {
	int age=24;
	
	public void coustomer(String name) {
		System.out.println("My name is"+name);
	}
	
    //acessmodifer //static keyword  //return type  //methodname  //string type list argumments it will aceepect
	public        static             void            main(String args[]) {
  
		//object cration  
		Myntra obj= new Myntra();
		obj.coustomer("Rohith");
		System.out.println(obj.age);
		
		
	}
}

// access modifers 
//public 