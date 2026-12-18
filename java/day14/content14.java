import java.io.*;
class process{
	public static int count;
	public process(){
		count=0;
	}
	public void inc(){
		count++;
	}
	public void disp(){
		System.out.println(count);
	}
}
public class sample{
	public static void main(String []args){
		process p1=new process();
		process p2=new process();
		process p3=new process();
		p1.inc();
		p2.inc();
		p3.inc();
		p1.disp();
		p2.disp();
		p3.disp();

	}
}


--------------------------------------------------------------------------------------------------------------------------------------------------

import java.io.*;

class myclass1
//final class myclass1
{

  public int a=100;
  // public final int a=100;

  public void method1()
  //public final void method1()
  {
     a=200;
  }


}

class myclass2 extends myclass1
{

 public void method1()
  {
     System.out.println(" overriding method1 of myclass1 "+a);
  }



}

class sample
{

  public static void main(String []args)
  {
        myclass2 c1=new myclass2();
	c1.method1();
  }

}


--------------------------------------------------------------------------------------------------------------------------------------------------

import java.io.*;


interface iBank1
{

  void deposit();
  void withdraw();

}

interface iBank2 
{
  void upi();
}

class hdfc implements iBank1, iBank2
{

   public void deposit()
   {
     System.out.println(" code for deposit");
   } 

   public void withdraw()
   {
     System.out.println(" code for withdraw");
   }

   public void upi()
   {
     System.out.println(" code for UPI transaction ");
   }  



}


