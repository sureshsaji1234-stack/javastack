Getters and Setters:
----------------------------

import java.io.*;
import java.util.*;
class process{
	private int rollNo;
	private String name;
	private int mark;
	public int getRollNo(){
		return rollNo;
	}
	public String getName(){
		return name;
	}
	public int getMark(){
		return mark;
	}
	public void setRollNo(int r){
		rollNo=r;
	}
	public void setName(String n){
		name=n;
	}
	public void setMark(int m){
		mark=m;
	}
}

class sample{
	public static void main(String []args){
		process p1=new process();
		p1.setRollNo(21);
		p1.setName("Sarjith");
		p1.setMark(78);
		System.out.println("Student Roll Number: "+p1.getRollNo());
		System.out.println("Student Name: "+p1.getName());
		System.out.println("Student Mark: "+p1.getMark());
		
	}
}

-----------------------------------------------------------------------------------------------
collections:
---------------

import java.io.*;
import java.util.*;
class sample{
	public static void main(String []args){
		HashMap<String,Integer> e=new HashMap<>();
		e.put("aaaa",10);
		e.put("bbbb",10);
		e.put("cccc",10);
		e.put("dddd",10);
		e.put("eeee",10);
		for(Map.Entry obj:e.entrySet()){
			System.out.println(obj.getKey()+" "+obj.getValue());
		}
		
	}
}


-----------------------------------------------------------------------------------------------


import java.io.*;
import java.util.*;
class sample{
	public static void main(String []args){
		ArrayList al=new ArrayList();
		al.add(10);
		al.add(20.3f);
		al.add(10.1234);
		al.add(true);
		al.add("asdf");
		for(Object e : al){
			System.out.println(e);
		}
	}	
}

-----------------------------------------------------------------------------------------------

import java.io.*;
import java.util.*;
class sample{
	public static void main(String []args){
		HashSet<Integer> e=new HashSet<>();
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

-----------------------------------------------------------------------------------------------



