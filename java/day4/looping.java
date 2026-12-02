import java.io.*;
import java.util.*;
public class looping{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		int size=1000;
		int mbdownloaded=0;
		int timer=0;
		while(mbdownloaded<=size){
			if(mbdownloaded==size){
				System.out.println("Download completed:"+mbdownloaded);
				break;
				
			}
			else{
				System.out.println("Download in progress: "+mbdownloaded);
				mbdownloaded+=100;
			}
		}
		
		
		
	}

}