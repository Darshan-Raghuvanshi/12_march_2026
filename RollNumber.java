import java.util.*;
public class RollNumber {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n: ");
        int n=sc.nextInt();
         //declare an array
         int rollNumber[];
         //create
         rollNumber=new int[n];
         //Take user input
         for(int i=0; i<n;i++){
            rollNumber[i]=sc.nextInt();
         }
          System.out.println("enter the value of n");
          //Declare
         for(int j=2;j<n;j=j+2){
           System.out.println(rollNumber[j]);
           
         }
    }
}
