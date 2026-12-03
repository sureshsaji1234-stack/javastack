import java.io.*;
import java.util.*;
public class arrays{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the length of your array:");
		int n=sc.nextInt();
		char []arr=new char[n];
		for(int i=0;i<n;i++){
			System.out.println("Enter element "+(i+1)+" :");
			arr[i]=sc.next().charAt(0);
		}
		System.out.println("Array:");
		for(int i=0;i<n;i++){
			System.out.println(arr[i]);
		}
	}

}



