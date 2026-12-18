import java.io.*;


interface iBank1
{

  void deposit();
  void withdraw();

}

interface iBank2 
{
  void upi();
}

class hdfc implements iBank1, iBank2
{

   public void deposit()
   {
     System.out.println(" code for deposit");
   } 

   public void withdraw()
   {
     System.out.println(" code for withdraw");
   }

   public void upi()
   {
     System.out.println(" code for UPI transaction ");
   }  



}


class sample1
{

  public static void main(String []args)
  {
     hdfc h1=new hdfc();

     h1.deposit();
     h1.withdraw();
     h1.upi();

  }

}