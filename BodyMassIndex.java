
package body.mass.index;

import java.util.Scanner;

public class BodyMassIndex {
    public static void main(String[] args) {
        
        Scanner w =new Scanner(System.in);
        System.out.println("enter yuor w  ");
        double W=w.nextDouble();
        System.out.println("enter your h");
        double h=w.nextDouble();
        double BMI=W/(h*h);
        if(BMI<18.5) {System.out.println("yuo have underweight");}
        if(BMI>=18.5 &&BMI<25) {System.out.println("you are normal");} 
        if(BMI>=25 && BMI<30) {System.out.println("you are overwieght");}
        if(BMI>=30) System.out.println("you are obese");
                  
    }
    
}
