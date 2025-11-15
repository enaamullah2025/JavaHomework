
package guessnumber;

import java.util.Scanner;


public class Guessnumber {


    public static void main(String[] args) {
        
    
      int number=(int)(Math.random()*100);
        Scanner scanner=new Scanner(System.in);
        System.out.println("enter your guess:");
       int guess=0;
        while(guess!=number){
             guess=scanner.nextInt();
           
            if(guess>number){
                System.out.println("your guess is high try again:");}
            else if(guess<number){
                System.out.println("your guess is low try again:");}
            else if(guess==number){
                System.out.println("your guess is true "+number);
              break;
    }
        } 
}
}