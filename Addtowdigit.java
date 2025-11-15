
package addtowdigit;

import java.util.Scanner;


public class Addtowdigit {

    
    public static void main(String[] args) {
        
       int number=1;
           int count=0;
           Scanner scanner=new Scanner(System.in);
           while(number<=5){
           int num1=(int)(Math.random()*10);
           int num2=(int)(Math.random()*10);
               System.out.println("what is: "+num1+" +"+num2);
           int result=num1+num2;
           int answer =scanner.nextInt();
           if(answer==result){
               count++;
           }
          number++;
           }
           System.out.println("your correct answer is :"+count+" and your false answer is "+(5-count));
          
    }
    
}
