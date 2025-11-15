
package hextodecimal;

import java.util.Scanner;

public class Hextodecimal {

    public static void main(String[] args) {
        
     Scanner s = new Scanner(System.in);
     
     System.out.print("Enter a hex digit: ");
     String hexstring=s.next();
    
     if(hexstring.length()!=0){System.out.println("you most exactly one character");
     return;}
     char ch=Character.toUpperCase(hexstring.charAt(0));
     if(Character.isDigit(ch)){System.out.println("the hex digit is: "+ch);}
     else if(ch>='A'&&ch<='f'){
         int value=ch-'A'+10;
         System.out.println("the decimal value for hex digit :"+ch+"is"+value);}
     else System.out.println(ch+" is an invalid inpout");
    }
    
}
