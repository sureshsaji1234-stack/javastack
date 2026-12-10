import java.io.*;
import java.util.*;
class process{
	private int a,b,c;
	public process(){
		a=100;
		b=50;
	}
	public void addition(){
		c=a+b;
		System.out.println("result is: "+c);
	}
	

} 
public class sample1{
	public static void main(String []args){
		process p1=new process();
		p1.addition();
		
	}

}

----------------------------------------------------------------------




import java.io.*;
import java.util.*;
class process{
	private int a,b,c;
	private String name;
	public process(){
		a=100;
		b=50;
	}
	public process(int x,int y){
		a=x;
		b=y;
	}
	public process(String s){
		name=s;
	}
	
	public void addition(){
		c=a+b;
		System.out.println("result is: "+c);
	}
	public void hello(){
		
		System.out.println("hello "+name+" !");
	}
	

} 
public class sample1{
	public static void main(String []args){
		process p1=new process();
		p1.addition();
		process p2=new process(45,34);
		p2.addition();
		process p3=new process("asdfghj");
		p3.hello();
	}

}



----------------------------------------------------------------------



import java.io.*;
import java.util.*;
class process{
	public int a,b,c;
	public String n;
	public void init(){
		a=100;
		b=50;
		n="Java";
	}
	public void addition(){
		c=a+b;
		System.out.println("result is: "+c);
	}

}
class process2 extends process{
	public void subtraction(){
		c=a-b;
		System.out.println("result is: "+c);
	}
	public void prog(){
		System.out.println(n+" programming");
	}
}
public class sample1{
	public static void main(String []args){
		process2 p2=new process2();
		p2.init();
		p2.addition();
		p2.subtraction();
		p2.prog();
		
	}

}


----------------------------------------------------------------------


import java.io.*;
import java.util.*;
class process{
	public int a,b,c;
	public void init(){
		a=100;
		b=50;
	}


}
class process2 extends process{
	public void addition(){
		c=a+b;
		System.out.println("result is: "+c);
	}
}
class process3 extends process2{
	public void subtraction(){
		c=a-b;
		System.out.println("result is: "+c);
	}
}
public class sample1{
	public static void main(String []args){
		process3 p=new process3();
		p.init();
		p.addition();
		p.subtraction();
		
	}

}



