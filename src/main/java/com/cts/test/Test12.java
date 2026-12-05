package com.cts.test;

public class Test12 {

	public static void main(String[] args) {
		String str="Ajj bahut kaam kiya hu";
		//StringBuilder sn=new StringBuilder(str);
		//System.out.println(sn.reverse());
		String temp=""; String rev="";
		char[] arr=str.toCharArray();
		 for(int i=arr.length-1; i>=0;i--) {
			 temp=temp+arr[i];
			 if(arr[i]==32 || i==0) {
				 rev=temp;
			 }
		 }
		 System.out.println(rev);
	}
}
