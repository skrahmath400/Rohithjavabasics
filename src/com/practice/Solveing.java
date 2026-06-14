package com.practice;

import java.util.ArrayList;

public class Solveing {
public static void main(String args[]) {
	

	
	int ar[]= {2, 7, 11, 15};
    int target=9;
    int j=0;
    int sum=0;
    ArrayList<Integer> res= new  ArrayList<Integer>();	
    for(int i=0;i<ar.length;i++) {
     sum=sum+ar[i];
     if(sum==target) {
    	 res.add(i-1);
    	 res.add(i);
     }
     while(sum>target) {
    	 sum=sum-ar[i];
    	 i++;
    	
     }
    }
    System.out.println(res);

}
}

