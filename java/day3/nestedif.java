import java.util.*;
import java.io.*;
public class nestedif{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your mark:");
		int mark=sc.nextInt();
		System.out.println("Enter your fees:");
		float fee=sc.nextInt();
		if(mark>90){
			fee=0;
			System.out.println("Full Scholarship");
			System.out.println("Fees: " + fee);
		}

		else if(mark>80 && mark<=90){
			float offer=3*fee/4;
			System.out.println(offer);
			fee=fee - offer;
			System.out.println("75% scholarship. fee is: " + fee);
		}
		else if(mark>70 && mark<=80){
			float offer=fee/2;
			fee-=offer;
			System.out.println("50% scholarship. fee is: " + fee);
		}
		else if(mark>70 && mark<=80){
			float offer=fee/4;
			fee-=offer;
			System.out.println("25% scholarship. fee is: " + fee);
		}
		else if(mark<=70){
			System.out.println("No scholarship. fee is: " + fee);
		}

}

}