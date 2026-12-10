import  java.util.Scanner;
public class CheckOddEven {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the no you want to check");
        int input = sc.nextInt();
        int sum = (input %2);
        if (sum ==0){
        System.out.println("IT is an even no: ");}
        else{
            System.out.println("IT is an odd no: ");
        }
         sc.close();
        }
   
    
}
