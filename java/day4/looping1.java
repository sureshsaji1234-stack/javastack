import java.io.*;
import java.util.*;
public class looping1{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		int[] cart={23,23,34,56,54,23,55,77,33,45};
		System.out.println("enter your cash:");
		int cash=sc.nextInt();
		for(int i=0;i<cart.length;i++){
			if(cart[i]>cash){
				System.out.println("Insufficient balance. Change: "+cash);
				break;
			}
			else{
				cash-=cart[i];
				System.out.println("cart item paid. amount: "+cart[i]+" Balance: "+cash);
				if(i==cart.length-1){
					System.out.println("Transaction complete. Balance: "+cash);
				}
				
			}
		}
		
		
	}

}