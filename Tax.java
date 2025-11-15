
package tax;

import java.util.Scanner;

public class Tax {
    public static void main(String[] args) {
        
      Scanner money=new Scanner(System.in);
        System.out.println("enter yuor amont");
       double x=money.nextDouble();
       if(x>0 && x<5000) System.out.println(x=( x*0)/100);
       if(x>5000 && x <=12500) System.out.println(x=2*(x-5000)/100);
       if(x>12500  && x<=100000)  System.out.println(x=10*( x-12500)/100);
        
    }
    
}
