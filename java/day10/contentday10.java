import java.io.*;
import java.util.*;
class chairs{
	private String type;
	private int price;
	private String colour;
	public void cc(){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter:");
		//sc.nextLine();
		System.out.println("Enter type:");
		type=sc.nextLine();
		System.out.println("Enter type, price :");
		price=sc.nextInt();
		sc.nextLine();
		System.out.println("Enter type, price and colour for chair :");
		colour=sc.nextLine();
		
	}
	public void display(){
		System.out.println("Chair type: "+type+" price: "+price+" colour: "+colour);
	}
	

} 
public class oops{
	public static void main(String []args){
		chairs c1=new chairs();
		c1.cc();
		c1.display();
		
	}

}


-----------------------------------------------------------------------------------------------------------------------------------------------------------

import java.io.*;
import java.util.*;
class city{
	private String Name;
	private String famousLoc;
	private int zipcode;
	public void citydetails(){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Name:");
		Name=sc.nextLine();
		System.out.println("Enter its famous location:");
		//sc.nextLine();
		famousLoc=sc.nextLine();
		System.out.println("Enter zipcode:");
		zipcode=sc.nextInt();
		
	}
	public void display(){
		System.out.println("City Name: "+Name+" famous location: "+famousLoc+" Zip code: "+zipcode);
	}
	

} 
public class oops{
	public static void main(String []args){
		city c1=new city();
		city c2=new city();
		c1.citydetails();
		c2.citydetails();		
		c1.display();
		c2.display();
		
	}

}
