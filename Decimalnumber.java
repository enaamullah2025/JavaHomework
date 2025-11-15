
package decimalnumber;

import java.util.Scanner;


public class Decimalnumber {


    public static void main(String[] args) {
        
        Scanner scanner= new Scanner(System.in);
        System.out.println("enter a decimal number :");
        int decimal=scanner.nextInt();
        String hex="";
        while(decimal!=0){
            int hexvalue=decimal%16;
            char hexdigit=(0<=hexvalue && hexvalue<=9)?
                    (char)(hexvalue+'0'): (char)(hexvalue -10+'A');
            hex=hexdigit+hex;
            decimal= decimal/16;
                    
        }
        System.out.println("The hex number is :"+hex);
    }
    
}
