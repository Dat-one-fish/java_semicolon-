public class PrimeNumbers{
public static void main( String[]args){

int numOfPrimeNumbers = 0;

for (int number = 1; number <= 100; number++) {
      int counter = 0;

    for (int index = 1; index <= number; index++) {

        if (( number % index) == 0) {
            counter++;
          
             }       
            }
    if ( counter == 2 ){
        numOfPrimeNumbers++;
        System.out.println( number);
      }
    }
System.out.printf("there are %d prime numbers between 1-100 \n", numOfPrimeNumbers );
   }
 }            
   
 
