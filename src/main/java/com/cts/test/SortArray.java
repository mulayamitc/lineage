package com.cts.test;


public class SortArray {

	public static void main(String[] args) {
 
		int[] arr= {5,6,2,4,3,7,9,1,0,23};
		
		for(int i=0;i<arr.length;i++) {
			for(int j=i+1; j<arr.length;j++) {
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
