package com.cts.test;

import java.util.Scanner;

public class StringRev {

	public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the string....");
        String str=sc.nextLine();
        char[] arr=str.toCharArray();
        String temp="";
        String rev="";
        for(int i=arr.length-1; i>=0; i--) {
        	temp=temp+arr[i];
        	if(arr[i]==32 || i==0) {
        		rev=temp;
        	}
        }
         System.out.println(rev);        
	}

}
