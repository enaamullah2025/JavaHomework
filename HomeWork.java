
package home;


public class HomeWork {

    public static void main(String[] args) {
// 1- The area of a circle
        final double PI = 3.14;
        double r = 4.2;
        double A = PI*r*r;
        System.out.println("The area of circle: " + A);
        
//2- The perimeter of a rectangle
        double x = 2.3;
        int y = 5;
        double p = 2*(x+y);
        System.out.println("The perimeter of rectangle: " + p);

//3- Simple inetrest
        long P =  200000;
        short R = 2;
        int T = 6;
        double SI = p*R*T/100;
        System.out.println("The Simple Interst equals: " + SI);
        
//4- Swap two numbers
        short a = 5;
        short b = 4;
        System.out.print("x= "+a); System.out.println(" y= "+b);
        System.out.print("x= "+b); System.out.println(" y= "+a);
        
//5- Even or odd numbers
        byte i = 5;
        if (i %2==0)
        System.out.println(i + " is Odd number");
        else {System.out.println(i + " is Even number");
        }

//6- Sum of first n natural numbers
        int n = 5;
        int result = n*(n+1)/2;
        System.out.println("Sum of first " + n +" natural numbers: " + result);

//7- Convert celsius to fahrenheit
        double C = 27;
        double F = (9*C+160)/5;
        System.out.println(C + " degrees celsius equals " + F + " degrees fahrenheit.");

//8- Maximum of two numbers
        int h = 56;
        int j = 12;
        System.out.println("Maximam between " + h + " and " + j + " is: " + Math.max(h, j));

//9- Check leap year
        int Year = 1404;
        int year = 1404;
        boolean isLeap = (Year % 4 == 2);
        System.out.print("Is " + year + " leap year? ");
        System.out.println(isLeap ? "Yes" : "No");

//10- Reverse a number
        int number = 123;
        String reversed = new StringBuilder(String.valueOf(number)).reverse().toString();
        System.out.println("123 reverse is: " + reversed);

    }
    
}
