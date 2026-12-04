import java.io.*;
import java.util.*;
public class arrprocess{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter array size:");
		int n=sc.nextInt();
		int []arr=new int[n];
		int pc=0;
		int nc=0;
  		int z=0;
		for(int i=0;i<n;i++){
			System.out.println("Enter element "+(i+1)+" :");
			arr[i]=sc.nextInt();
			if(arr[i]==0){
				z++;
			}
			else if(arr[i]>0){
				pc++;
			}
			else if(arr[i]<0){
				nc++;
			}
		}
		System.out.println("Positive count: "+pc);
		System.out.println("negative count: "+nc);
		System.out.println("zeros count: "+z);
		

	}
}

-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

import java.io.*;
import java.util.*;
public class arrprocess{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter array size:");
		int n=sc.nextInt();
		int []arr=new int[n];
		for(int i=0;i<n;i++){
			System.out.println("Enter element "+(i+1)+" :");
			arr[i]=sc.nextInt();
		}
		boolean flag=true;
		for(int i=0;i<n;i++){
			int count=1;
			if(i>0){
				for(int j=0;j<i;j++){
					if(arr[i]==arr[j]){
						flag=false;
					}
				}
			}

			if(flag){
				for(int j=0;j<n;j++){
					if(i!=j && arr[i]==arr[j]){
						count++;
					}
				
				}
				System.out.println(arr[i]+" "+count);
				
			}
			flag=true;
		}
		
		

	}
}


-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

import java.io.*;
import java.util.*;
public class arrprocess{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter array size:");
		int n=sc.nextInt();
		int []arr=new int[n];
		int total=0;
		for(int i=0;i<n;i++){
			System.out.println("Enter element "+(i+1)+" :");
			arr[i]=sc.nextInt();
			total+=arr[i];
		}
		System.out.println("sum of the elements in the array is: "+total);

		

	}
}

-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------



import java.io.*;
import java.util.*;
public class arrprocess{
	public static void main(String[] args){

		int n=50;
		for(int j=2;j<n;j++){

			boolean flag=true;
			for(int i=2;i<(j/2)+1;i++){
				if(j%i==0 && j!=i){
					flag=false;
					break;
				}
			}
			if(flag){
				System.out.print(j+"  ");
			}


		}


	}
}


-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

import java.io.*;
import java.util.*;
public class arrprocess{
	public static void main(String[] args){

		
		int []arr1={10,20,30,40,50};
		int []arr2={100,200,300,400,500};
		int []arr3=new int[arr1.length];
		for(int i=0;i<arr1.length;i++){
			arr3[i]=arr1[i]+arr2[i];
		}
		for(int i=0;i<arr3.length;i++){
			System.out.print(arr3[i]+"  ");
		}
		


	}
}


-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------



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


-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------



