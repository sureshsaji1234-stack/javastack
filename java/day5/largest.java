import java.io.*;
import java.util.*;
public class largest{
	public static void main(String[] args){
		int []arr={145,34,3,23,55,33,23,4,10};
		int big=arr[0];
		int second=0;
		for(int i=0;i<arr.length;i++){
			if(arr[i]>big){
				second=big;
				big=arr[i];
			}

			else if(arr[i]>second && arr[i]<big){
				second=arr[i];
			}
		}

		System.out.println("big "+big+" sec "+second);
	}
}