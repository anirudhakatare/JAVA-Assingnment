import java.util.Scanner;


public class Calculator_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("wellcome to java calculator");
        System.out.println("Enter the first no: ");
        int num_1 = sc.nextInt();
        System.out.println("Enter the second no: ");
        int num_2 = sc.nextInt();
        System.out.println("+  Addition");
        System.out.println("-  Subtraction");
        System.out.println("*  Multiplication");
        System.out.println("/  Division");
        System.out.println("Which operation you want to perform");
        char operation = sc.next().charAt(0);



        if(operation == '+'){
            int sum = num_1 + num_2;
            System.out.println("YOUR ANSWER IS!........"+ sum);
        }
        else if (operation == '-' ) {
            int sub = num_1 - num_2;
            System.out.println("YOUR ANSWER IS!........" + sub);
        }
        else if (operation == '*' ) {
            int mul = num_1 * num_2;
            System.out.println("YOUR ANSWER IS!........" +mul);            
        }
        else if (operation == '/' ) {
            if (num_2!=0) {
            double div = (double) num_1 / num_2;
            System.out.println("YOUR ANSWER IS!........" + div);
            }
            else {
            System.out.println("Enter the valid value");
        }

        }
        else{
            System.out.println("Enter valid Operation");
        }
        sc.close();
    }
    
}
