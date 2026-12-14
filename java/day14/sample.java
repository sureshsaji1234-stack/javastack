import java.io.*;
import java.util.*;

abstract class c1{
	public abstract void dispcircle();
		
	public abstract void dispsquare();

}
class c2 extends c1{
	public void dispcircle(){
		System.out.println("new circle");
	}
	public void dispsquare(){
		System.out.println("new square");
	}
}
public class sample{
	public static void main(String []args){
		c1 c=new c2();
		c.dispcircle();
		c.dispsquare();
	}
}