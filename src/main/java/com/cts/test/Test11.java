package com.cts.test;

public class Test11 {

	public static void main(String[] args) {
      int[] arr= {10,45,67,54,23,11,0,2,4,1};
      
      for(int i=0; i<arr.length;i++) {
    	  for(int j=i+1;j<arr.length;j++) {
    		  int temp=0;
    		  if(arr[i]>arr[j]) {
    			  temp=arr[i];
    			  arr[i]=arr[j];
    					arr[j]=temp; 
    		  }
    	  }
    	  System.out.print(arr[i]+" ");
      }
	}

}
