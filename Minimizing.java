
package minimizing;



public class Minimizing {

    public static void main(String[] args) {
      //Minimizing numeric errors
                  double sum=0;
              for(double i=0.01; i<=1.0;i+=0.01){
                  sum +=i;
                  System.out.println(sum);}
    }
    
}
