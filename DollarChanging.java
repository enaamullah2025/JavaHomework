
package dollarchanging;

import java.util.Scanner;

public class DollarChanging {

    public static void main(String[] args) {
        
       Scanner daller=new Scanner(System.in);
      System.out.println("enter your amont:");
int dollar = daller.nextInt();
int cent = dollar*100;
int nickle=cent/5;
int dime =cent/10;
int quarter =cent/25;
System.out.println("the "+dollar+ " dollars = "+ cent + " cents"+"\nthe "+dollar+ " dollars = "+ nickle + " nikles"+"\nthe "+dollar+ "dollars = "+dime +"dimes"+"\nthe "+dollar+ "dollars = "+quarter+ "quarters");
    }
    
}
