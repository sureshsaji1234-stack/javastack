import java.util.*;
public class unit{
	public static void main(String[] args){
		Scanner sc =new Scanner(System.in);
		System.out.println("enter the unit:");
		int u=sc.nextInt();
		int price=0;
		if(u>400){
			int a;
			a=u-400;
			price+=a*5;
			price+=900;
			System.out.println("price: " + price);
		}
		else if(u>300 && u<=400){
			int b=u-300;
			price+=b*4;
   			price+=500;
			System.out.println("price: " + price);
		}
		else if(u>200 && u<=300){
			int c=u-200;
			price+=c*3;
			price+=200;
			System.out.println("price: " + price);
		}
		else if(u>100 && u<=200){
			int d=u-100;
			price+=d*2;
			System.out.println("price: " + price);
		}
		else if(u<100){
			System.out.println("Free");
		}

}
}