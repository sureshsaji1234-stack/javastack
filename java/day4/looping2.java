import java.io.*;
import java.util.*;
public class looping2{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		int balance=5000;
		System.out.println("enter the product:");
		String prod=sc.next();
		System.out.println("enter the price:");
		int price=sc.nextInt();
		while(price<=balance){
			balance-=price;
			System.out.println("Purchased product "+prod+" : "+price+". Do you want to buy anything else");
			System.out.println("enter the product:-do not fill if not needed-");
			prod=sc.next();
			if(!prod){
				System.out.println("Balance: "+balance);
				break;
			}
			else{
				System.out.println("enter the price:");
		 		price=sc.nextInt();
			}
			
		}
		
		
		
	}

}