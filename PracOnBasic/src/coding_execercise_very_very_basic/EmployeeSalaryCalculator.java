import java.math.BigDecimal;
import java.util.Scanner;
import java.math.RoundingMode;

public class EmployeeSalaryCalculator {
    private static final BigDecimal HRA_RATE = new BigDecimal("0.20");
    private static final BigDecimal DA_RATE = new BigDecimal("0.10");
    private static final BigDecimal PF_RATE = new BigDecimal("0.12");
    private static final BigDecimal TAX_RATE = new BigDecimal("0.05");
    private static final BigDecimal MONTHS_IN_YEAR = new BigDecimal("12");
    private static final BigDecimal ZERO = BigDecimal.ZERO;
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("======Employee Information======");
        System.out.println("Employee ID: ");
        String employeeId = scanner.nextLine();

        System.out.println("Employee Name: ");
        String employeeName = scanner.nextLine();

        System.out.println("Department: ");
        String department = scanner.nextLine();

        System.out.println("Designation: ");
        String designation = scanner.nextLine();

        System.out.println("Age: ");
        int age = Integer.parseInt(scanner.nextLine());

        System.out.println("\n========Salary Information======");

        BigDecimal basicSalary = readAmount(scanner, "Basic Salary: ");
        BigDecimal bonus = readAmount(scanner, "Monthly Bonus: ");

        //calculate allowances
        BigDecimal hra = basicSalary.multiply(HRA_RATE);
        BigDecimal da = basicSalary.multiply(DA_RATE);

        //calculate gross salary
        BigDecimal grossSalary = basicSalary.add(hra).add(da).add(bonus);

        //calculate deductions
        BigDecimal pf = basicSalary.multiply(PF_RATE);
        BigDecimal tax = grossSalary.multiply(TAX_RATE);
        BigDecimal totalDeductions = pf.add(tax);

        //calculate net salary
        BigDecimal netSalary = grossSalary.subtract(totalDeductions);

        //calculte annual salary
        BigDecimal annualGrossSalary = grossSalary.multiply(MONTHS_IN_YEAR);
        BigDecimal annualNetSalary = netSalary.multiply(MONTHS_IN_YEAR);

        System.out.println("\n=====Employee Salary Report=====");
        System.out.println("Employee ID: "+ employeeId);
        System.out.println("Employee Name: "+ employeeName);
        System.out.println("Department: "+ department);
        System.out.println("Designation: "+ designation);
        System.out.println("Age: "+ age);
        System.out.println("\n=====Earning=====");

        printAmount("Basic Salary", basicSalary);
        printAmount("HRA", hra);
        printAmount("DA", da);
        printAmount("Bonus", bonus);
        printAmount("Gross Salary", grossSalary);

        System.out.println("\n=====deductions======");
        printAmount("PF", pf);
        printAmount("Tax",tax);
        printAmount("Total deductions", totalDeductions);

        System.out.println("\n======Final Salary======");
        printAmount("Monthly net salary", netSalary);
        printAmount("Annual gross salary", annualGrossSalary);
        printAmount("Annual Net Salary", annualNetSalary);

        scanner.close();
    }

    private static BigDecimal readAmount(Scanner scanner, String message){
        System.out.print(message);
        BigDecimal amount = new BigDecimal(scanner.nextLine());
        if(amount.compareTo(ZERO) < 0){
            throw new IllegalArgumentException("Salary amount cannot be negative");
        }
        return amount;
    }

    private static void printAmount(String label, BigDecimal amount){
        System.out.println(label+": "+amount.setScale(2, RoundingMode.HALF_UP));
    }
}
