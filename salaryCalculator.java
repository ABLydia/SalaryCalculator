import java.util.Scanner;
public class salaryCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double salary;
        double bonusA = 0.1;
        double bonusB = 0.05;

        System.out.println("What is your salary? ");
        salary = input.nextDouble();

        if (salary > 5000) {
            // add a bonus of 10 percent
            salary += salary * bonusA;
            // display total salary
            System.out.printf("Your total salary is: ");
            System.out.println(salary);
        } else {
            // add a bouns of 5%
            salary += salary * bonusB;
            System.out.printf("Your total salary is: ");
            System.out.println(salary);
        }

        input.close();
    } 
}
