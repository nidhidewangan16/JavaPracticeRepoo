import java.util.Scanner;
public class EligibilityChecker{
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.println("Enter your age: ");
        int age = s.nextInt();

        System.out.println("Enter years of expereince: ");
        int experience = s.nextInt();

        System.out.println("Do you know Java? (true/false): ");
        boolean hasJavaSkill = s.nextBoolean();

        System.out.println("Are you blocked? (true/false): ");
        boolean isBlocked = s.nextBoolean();

        boolean isAgeEligible = age >= 21;
        boolean isExpereinceEligible = experience >= 3;

        boolean isEligible = isAgeEligible && isExpereinceEligible && hasJavaSkill && !isBlocked;

        String message = isEligible ? "Congratulations! you are eligible." : "Sorry! you are not eligible";

        System.out.println("\n------Eligibility Result-------");
        System.out.println("Age eligible: "+isAgeEligible);
        System.out.println("Expereince eligible: "+isExpereinceEligible);
        System.out.println("Java skill available: "+hasJavaSkill);
        System.out.println("Blocked: "+isBlocked);
        System.out.println(message);

        s.close();
    }
}