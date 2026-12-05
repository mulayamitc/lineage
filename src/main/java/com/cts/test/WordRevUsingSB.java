package com.cts.test;

public class WordRevUsingSB {

	public static void main(String[] args) {
      String str="I am from prayagraj";
       String[] word=str.split(" ");
       for(String words:word) {
    	   StringBuilder sb=new StringBuilder(words);
    	   System.out.print(sb.reverse()+ " ");
       }
	}

}
