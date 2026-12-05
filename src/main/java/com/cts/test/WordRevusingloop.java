package com.cts.test;

public class WordRevusingloop {

	public static void main(String[] args) {
     String str="Amar Bahadur Yadav";
     String[] str1=str.split(" ");
     for(String str2:str1) {
    	 for(int i=str2.length()-1; i>=0;i--) {
    		 System.out.println(str2.charAt(i));
    	 }
     System.out.print(" ");
     }
	}

}
