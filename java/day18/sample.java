import java.io.*;
import java.util.*;
class sample{
	public static void main(String []args){
		TreeSet<Integer> e=new TreeSet<>();
		e.add(20);
		e.add(40);
		e.add(10);
		e.add(30);
		e.add(50);
		for(int obj: e){
			System.out.println(obj);
		}
		
	}
}
