
import java.util.*;
import java.io.*;
class process{
	public void addition(int a,int b){


		int c=a+b;
		System.out.println("Total: "+c);
	}

	

}
public class object{
	public static void main(String []args){
		process p1=new process();
		int a=1000;
		int b=2000;
		p1.addition(a,b);
	}
	
	
}



-------------------------------------------------------------------------------------------------------------------------------------------------



import java.util.*;
import java.io.*;
class process{
	public int addition(int a,int b){


		int c=a+b;
		return c;
	}

	

}
public class object{
	public static void main(String []args){
		process p1=new process();
		int a=1000;
		int b=2000;
		int result=p1.addition(a,b);
		System.out.println("Total: "+result);
	}
	
	
}


--------------------------------------------------------------------------------------------------------------------------------------------------


import java.util.*;
import java.io.*;
class process{
	public int addition(){
		int a=350;
		int b=150;
		int c=a+b;
		return c;
	}

	

}
public class object{
	public static void main(String []args){
		process p1=new process();
		int result=p1.addition();
		System.out.println("Total: "+result);
	}
	
	
}


--------------------------------------------------------------------------------------------------------------------------------------------------

//with parameter with return

import java.util.*;
import java.io.*;
class process{
	public String oddeven(int a){
		if(a%2==0){
			return "even";
		}
		else{
			return "Odd";
		}
	}

	

}
public class object{
	public static void main(String []args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number:");
		int a=sc.nextInt();
		process p1=new process();
		String result=p1.oddeven(a);
		System.out.println("The given number is: "+result);
	}
	
	
}



-----------------------------------------------------------------------------------------------------------------------------------------------------
//no parameter with return

import java.util.*;
import java.io.*;
class process{
	public String oddeven(){
		int a=10;
		if(a%2==0){
			return "even";
		}
		else{
			return "Odd";
		}
	}

	

}
public class object{
	public static void main(String []args){
		process p1=new process();
		String result=p1.oddeven();
		System.out.println("The given number is: "+result);
	}
	
	
}

--------------------------------------------------------------------------------------------------------------------------------------------------

//no parameter no return

import java.util.*;
import java.io.*;
class process{
	public void oddeven(){
		int a=10;
		if(a%2==0){
			System.out.println("It is even number");
		}
		else{
			System.out.println("It is odd number");
		}
	}

	

}
public class object{
	public static void main(String []args){
		process p1=new process();
		p1.oddeven();
	}
	
	
}


---------------------------------------------------------------------------------------------------------------------------------------------------

//with parameter no return

import java.util.*;
import java.io.*;
class process{
	public void oddeven(int a){
		if(a%2==0){
			System.out.println("It is even number");
		}
		else{
			System.out.println("It is odd number");
		}
	}

	

}
public class object{
	public static void main(String []args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number:");
		int a=sc.nextInt();
		process p1=new process();
		p1.oddeven(a);

	}
	
	
}

-----------------------------------------------------------------------------------------------------------------------------------------------------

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
