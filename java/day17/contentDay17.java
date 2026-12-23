import java.io.*;
class thread1 extends Thread{
	public void run(){
		display();
	}
	public void display(){
		try{
			for(int i=1;i<=10;i++){
				System.out.println("m1:"+i);
				Thread.sleep(2000);
			}
		}
		catch(InterruptedException e){}
	}
}

class thread2 extends Thread{
	public void run(){
		display();
	}
	public void display(){
		try{
			for(int i=1;i<=10;i++){
				System.out.println("m2:"+i);
				Thread.sleep(1000);
			}
		}
		catch(InterruptedException e){}
	}
}
class thread3 extends Thread{
	public void run(){
		display();
	}
	public void display(){
		try{
			for(int i=1;i<=10;i++){
				System.out.println("m3:"+i);
				Thread.sleep(1500);
			}
		}
		catch(InterruptedException e){}
	}
}
class sample{
	public static void main(String []args){
		thread1 t1=new thread1();
		thread2 t2=new thread2();
		thread3 t3=new thread3();
		t1.start();
		t2.start();
		t3.start();
	}
}

---------------------------------------------------------------------------------------------------------

import java.io.*;
class HotelRoom{
	public synchronized void accessTheRoom(String msg,int n){
		try{
			System.out.println(msg);
			for(int i=0;i<n;i++){
				System.out.println("Waiting...");
				Thread.sleep(500);
			}
			System.out.println("Room is free");
		}
		catch(InterruptedException e){}
	}
}
class customer1 extends Thread{
	public HotelRoom hr;
	public void run(){
		hr.accessTheRoom("occupied by customer1",5);
	}
}
class customer2 extends Thread{
	public HotelRoom hr;
	public void run(){
		hr.accessTheRoom("occupied by customer2",6);
	}
}
class sample{
	public static void main(String []args){
		HotelRoom obj=new HotelRoom();
		customer1 c1=new customer1();
		customer2 c2=new customer2();
		c1.hr=obj;
		c2.hr=obj;
		c1.start();
		c2.start();
	}
}

