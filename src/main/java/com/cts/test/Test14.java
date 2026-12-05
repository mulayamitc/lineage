package com.cts.test;

public class Test14 {

	public static void main(String[] args) {
        String str="Hinduja Golbal Solution";
        String temp="";
        String op="";
        char[] arr=str.toCharArray();
        for(int i=0;i<=arr.length-1;i++) {
        	temp=temp+arr[i];
        	if(arr[i]==32) {
        		
        		op=temp+op;
        		op=" ";
        	}
        }
        op=temp+" "+op;
        System.out.println(op);
	}

}
