import java.util.Scanner;

    class StudentMarks
{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        //Declare an Array
        int marks[];
        //Create an Array
        marks = new int[5];
        //Take user input
        for(int i = 0;i<=4;i++){
            marks[i]=(int)(Math.random()*100);
        }
        //Display array
        for(int j=0;j<=4;j++){
            System.out.println(marks[j]);
        }
        

    }
}
