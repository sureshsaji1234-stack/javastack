import java.util.*;
public class sample2{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the string:");
		String name=sc.nextLine();
		char arr[]=new char[name.length()];
		for(int i=0;i<name.length();i++){
			arr[i]=name.charAt(i);

		}
	}
}