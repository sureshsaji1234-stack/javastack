import java.io.*;
import java.util.*;
public class arrprocess{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		int []arr={1,2,3,4,5,6,7,8,9};
		for(int i=0;i<arr.length;i++){
			System.out.print(arr[i]+" ");
		}
		System.out.println("");
		System.out.println("Enter the element you want to remove:");
		int n=sc.nextInt();
		for(int i=0;i<arr.length;i++){
			if(arr[i]==n){
				arr[i]=0;
				int t=0;
				for(int j=i;j<arr.length-1;j++){
					t=arr[j];
					arr[j]=arr[j+1];
					arr[j+1]=t;
				}
				break;
			}
		}
		for(int i=0;i<arr.length;i++){
			System.out.print(arr[i]+" ");
		}
		


	}
}