import java.util.Scanner;
public class Calculator{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter first number: ");
        double num1 = scanner.nextDouble();

        System.out.println("Enter operator (+, -, *, /): ");
        char operator = scanner.next().charAt(0);

        System.out.println("Enter second number: ");
        double num2 = scanner.nextDouble();

        double result = 0;
        boolean validOperation = true;

        switch (operator){
            case '+':
                result = num1 + num2;
                break;
            case '-':
                result = num1 - num2;
                break;
            case '*':
                result = num1 * num2;
                break;
            case '/':
                if(num2 == 0){
                    System.out.println("Error: Divison by 0 is not allowed");
                    validOperation = false;
                } else {
                    result = num1 / num2;
                }
                break;
            default:
                System.out.println("Invalid operator");
                validOperation = false;
        }
        if(validOperation){
            String numberType = result > 0 ? "Positive" : result < 0 ? "Negative" : "Zero";
            System.out.println("Result: "+ result);
            System.out.println("Result type: "+ numberType);
        }
        scanner.close();
    }
}