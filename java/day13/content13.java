access                  inside                 derived class                    outside class                derived class                  outside class
specifier               class                   same package                    same package                 outside package                outside package


public                   yes                          yes                          yes                              yes                           yes

 
private                  yes                          no                           no                               no                            no


protected                yes                          yes                          no                               yes                           no


friendly                 yes                          yes                          yes                              no                            no


protected friendly       yes                          yes                          yes                              yes                           no


-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------

virtual class


import java.io.*;
import java.util.*;

class c1{
	public void dispcircle(){
		System.out.println("circle");
	}
	public void dispsquare(){
		System.out.println("square");
	}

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








-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------

abstact class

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