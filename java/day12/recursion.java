import java.io.*;
class process{
	public int display(int n){
        if(n==1){
           return 1;
        }
        return n*display(n-1);
    }
    
}
public class recursion{
	public static void main(String[] args) {
		process r1= new process();
		int res=r1.display(5);
		System.out.println(res);
	}
}