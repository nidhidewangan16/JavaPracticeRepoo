import java.util.Scanner;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class BankingApplication{
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        BigDecimal balance = new BigDecimal("10000.00");
        boolean isAccountActive = true;
        int choice;

        do{
            System.out.println("\n===== BANKING SYSTEM =====");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Account Status");
            System.out.println("5. Exit");

            System.out.println("Enter your choice: ");

            if(!s.hasNextInt()){
                System.out.println("Invalid menu input.");
                s.next();
                choice = 0;
                continue;
            }
            choice = s.nextInt();
            switch(choice){
                case 1 -> {
                    System.out.println("Balance: "+balance);
                }
                case 2 -> {
                    if(!isAccountActive){
                        System.out.println("Account is inactive");
                        break;
                    }
                    System.out.println("Enter deposit amount: ");
                    BigDecimal amount = readAmount(s);
                    if(amount == null){System.out.println("Invalid amount");}
                    else{
                        balance = balance.add(amount);
                        System.out.println("Deposit successful");
                        System.out.println("Balance: "+balance);
                    }
                }
                case 3 -> {
                    if(!isAccountActive){
                        System.out.println("Account is inactive");
                        break;
                    }
                    System.out.print("Enter withdrawal amount: ");
                    BigDecimal amount = readAmount(s);

                    if(amount == null){
                        System.out.println("Invalid amount");
                    }else if(amount.compareTo(balance) > 0){
                        System.out.println("Insufficient balance");
                    }
                    else{
                        balance = balance.subtract(amount);
                        System.out.println("Withdrawal successful");
                        System.out.println("Balance: "+balance);
                    }
                }
                case 4 -> {
                    String status = isAccountActive ? "Active" : "Inactive";
                    System.out.println("Account status: "+status);
                }
                case 5 -> {
                    System.out.println("Thank you for banking");
                }
                default -> {
                    System.out.println("Invalid menu choice. ");
                }
            }
        } while (choice != 5);
        s.close();
    }
    private static BigDecimal readAmount(Scanner s){
        String input = s.next();
        try{
            BigDecimal amount = new BigDecimal(input).setScale(2, RoundingMode.UNNECESSARY);
            if(amount.compareTo(BigDecimal.ZERO) <= 0){
                return null;
            }
            return amount;
        }catch(NumberFormatException | ArithmeticException e){
            return null;
        }
    }
}