import java.io.*;
import java.util.*;

class process{
	public []int sort(arr[l]){
		int t=0;
		for(int j=0;j<l;i++){
			for(int i=0;i<l-1;i++){
				if(arr[i]>arr[i+1]){
					t=arr[i];
					arr[i]=arr[i+1];
					arr[i+1]=t;
				}
			}
		}
		return arr;
	}


	public String binarySearch(int []arr,int t){
		int n=
	}
}


public class sample1{
	public static void main(String []args){
		process p1=new process();
		int []arr={3,44,65,3,84,34,54,33};
		int l=arr.length();
		int []sarr=p1.sort
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		
		String res=p1.binarySearch(arr,t);
		
	}

}

