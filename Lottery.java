
package lottery;

import java.util.Scanner;

public class Lottery {
    public static void main(String[] args) {
        
        int lottery=(int)(Math.random()*100);
        Scanner i=new Scanner(System.in);
        System.out.println("enter your number :");
        int guess=i.nextInt();
        int l1=lottery/10;
        int l2=lottery%10;
        int g1=guess/10;
        int g2=guess%10;
        if(lottery==guess){  System.out.println("you win 10000$");}
        else if(g1==l2 && g2==l1) { System.out.println("you wwin 3000$");}
        else if(g1==l1 || g1==l2 || g2==l1 ||g2==l2){ System.out.println("you win 1000$");}
        else{ System.out.println("sorry");}
        System.out.println(lottery);


    }
    
}
