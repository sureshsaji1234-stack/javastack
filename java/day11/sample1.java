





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


