import java.util.Scanner;
import java.util.Arrays;

public class ReverseWord{
    public static void main( String [] args){

    Scanner scanner = new Scanner(System.in);
System.out.println("Enter Word:");

    String word = scanner.next();
int counter = 0;
String duplicate = " ";

String vowel = "AEIOUaeiou";
 

    int arrayLength = word.length();

int i = arrayLength-1; 

    
     String reverse = "";


for (; i >= 0; i-- ){

if (vowel.indexOf(word.charAt(i)) != -1){
 counter++;
}

        reverse += word.charAt(i) ;
}


for( int k = 0; k < arrayLength ;k++){
for (int l = k + 1; l <  arrayLength; l++){

if ( word.charAt(k) == word.charAt(l)){
 duplicate += word.charAt(k);
 


 
} 
}
}
System.out.println(reverse);
System.out.printf("Duplicate: %s \n ", duplicate);
System.out.println("Number Of Vowels");
    System.out.println(counter);


   







}
}

     
