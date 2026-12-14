import java.io.*;
class One{
int a = 100;
int b = 50 ;
int c ;
}

class Two extends One{
public void subtraction(){
c = a-b;
System.out.println(c);
}
}

class Three extends Two{
public void subtraction(int x,int y){
a = x ;
b = y ;
c = a -b;
System.out.println(c);
}
}
class sample1{
public static void main(String[] args){
Three m3 = new Three();
m3.subtraction();
}
}