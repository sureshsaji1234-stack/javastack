import java.util.*;
public class Main
{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
        // int profit=40000;
		// System.out.println("Enter the units");
		// int unit=sc.nextInt();
        // double price=profit/unit;
        // System.out.println("price of rice per kg: " + price);

        int n=sc.nextInt();
        int fact=1;
        for(int i=2;i<=n;i++){
            fact*=i;
        }
        System.out.println(fact);
	}
}