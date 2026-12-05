package com.cts.test;

public class Test13 {

	public static void main(String[] args) {
    String str="VasuDeva is from Mathura";
    /*    String temp="";
        String rev="";
        char[] arr=str.toCharArray();
        for(int i=arr.length-1;i>=0;i--) {
        	temp=temp+arr[i];
        	if(arr[i]==32 || i==0) {
        		rev=temp;
        	}
        }
        System.out.println(rev);
	}
 
 */
    StringBuilder sb=new StringBuilder(str);
    System.out.println(sb.reverse());
    
}
}
