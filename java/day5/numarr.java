import java.io.*;
import java.util.*;
public class numarr{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the length of your array:");
		int n=sc.nextInt();
		int []arr=new int[n];
		for(int i=0;i<n;i++){
			System.out.println("Enter element "+(i+1)+" :");
			arr[i]=sc.nextInt();
			
		}

		int t=0;
		for(int i=0;i<n-1;i++){
			for(int j=i+1;j<n;j++){
				if(arr[j]>arr[i]){
					t=arr[j];
					arr[j]=arr[i];
					arr[i]=t;
				}
			}
			
		}
		System.out.println("Sorted array");
		for(int i=0;i<n;i++){
			System.out.println(arr[i]);

			
		}
		System.out.println("Second Largest number: "+arr[1]);


	}

}