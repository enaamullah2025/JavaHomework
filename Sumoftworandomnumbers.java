package sumoftworandomnumbers;

import java.util.Scanner;

public class Sumoftworandomnumbers {

    public static void main(String[] args) {
        
       Scanner num=new Scanner(System.in);
   int num1=(int)(Math.random()*10);
    int num2= (int)( Math.random()*10);
    int s =num1+num2;
        System.out.println("enter result of"+num1+"+"+""+num2);
    int result=num.nextInt();
        if(s==result)   System.out.println("true"); 
        else if(!(s==result)){
            System.out.println("false");
         
          }
    
    
}
