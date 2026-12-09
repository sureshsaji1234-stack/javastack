import java.io.*;
import java.util.*;
class process{
	public int input(){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number:");
		int a=sc.nextInt();
		return a;
	}
	public void tables(int a){
		int c;
		for(int i=1;i<11;i++){
			c=a*i;
			System.out.println(a+" X "+i+" = "+c);
		}
	}

} 
public class sample1{
	public static void main(String []args){
		process p1=new process();
		System.out.println("Enter number for the multiplication table:");
		int n=p1.input();
		p1.tables(n);
	}

}

-----------------------------------------------------------------------------------------------------------------------------


import java.io.*;
import java.util.*;
class process{
	public int input(){
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		return a;
	}
	public String sinput(){
		Scanner sc=new Scanner(System.in);
		String a=sc.nextLine();
		return a;
	}
	public int calculator(int a,int b, String s){
		if(s.equals("+")){
			return (a+b);
		}
		else if(s.equals("-")){
			return (a-b);
		}
		else if(s.equals("*")){
			return (a*b);
		}
		else if(s.equals("/")){
			return (a/b);
		}
		else{
			return 0;
		}
	}

} 
public class sample1{
	public static void main(String []args){
		process p1=new process();
		System.out.println("Enter number 1:");
		int n1=p1.input();
		System.out.println("Enter number 2:");
		int n2=p1.input();
		System.out.println("Enter operator(either + - * / ):");
		String o=p1.sinput();
		int result=p1.calculator(n1,n2,o);
		System.out.println(n1+" "+o+" "+n2+"="+result);
		
	}

}

-----------------------------------------------------------------------------------------------------------------------------


