import java.util.*;
import java.io.*;
class process{
	public int addition(int a,int b){
		int c=a+b;
		return c;
	}
	public int input(){
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		return a;
	}
	

}
public class object{
	public static void main(String []args){
		process p1=new process();
		System.out.println("Enter no 1:");
		int a1=p1.input();
		System.out.println("Enter no 2:");
		int a2=p1.input();
		int total=p1.addition(a1,a2);
		System.out.println("Total is: "+total);

	}
	
	
}