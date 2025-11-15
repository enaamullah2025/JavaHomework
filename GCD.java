
package gcd;

import java.util.Scanner;


public class GCD {

    
    public static void main(String[] args) {
        
              Scanner scanner=new Scanner(System.in);
              System.out.println("enter first integer");
              int n1=scanner.nextInt();
              System.out.println("enter second integer");
              int n2=scanner.nextInt();
             int gcd=1;
             int x=2;
             while(x<=n1 && x<=n2){
             if(n1%x==0 && n2%x==0)
                 gcd=x;
             x++;
             }
           System.out.println("the gcd  "+n1+"  and "+n2+" is "+gcd);
    }
    
}
