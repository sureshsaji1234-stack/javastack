import java.util.*;
import java.io.*;
class uException extends Exception {
    uException(String s) {
        super(s);
    }
}

public class sample {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your age:");
		int age = sc.nextInt();
		try {
			if (age < 18) {
                		throw new uException("Not eligible to vote");
            		}
            		else {
                		System.out.println("Eligible to vote");
            		}
        	}
        	catch (uException e) {
            		System.out.println(e.getMessage());
        	}
    }
}

-------------------------------------------------------------------------------------------------------

import java.io.*;
import java.util.*;
class newException extends Exception{
	newException(String s){
		super(s);
	}
}

public class sample{
	public static void main(String []args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter product name:");
		String prod=sc.nextLine();
		try{
			if(prod.equals("laptop")){
				throw new newException("Product out of stock");
			}
			else{
				System.out.println("Order has been placed");
			}
			
		}
		catch(newException e){
			System.out.println(e.getMessage());
		}
	}
}


