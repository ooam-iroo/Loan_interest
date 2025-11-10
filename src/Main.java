import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        final byte MONTHS = 12;
        final byte PERCENTAGE = 100;

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the loan amount(in millions): ");
        int amount = scanner.nextInt();


        System.out.print("Anunual profit percentage? ");
        double annualProfit =  scanner.nextDouble();
        double monthlyProfit = annualProfit / MONTHS / PERCENTAGE;

        System.out.print("How many years is the repayment? ");
        int refund = scanner.nextInt();
        int installments = refund * MONTHS ;

        
        double parentheses = Math.pow( (1 + monthlyProfit) , installments);

        double everyInstallment =
                amount
                * monthlyProfit * parentheses
                / (parentheses - 1);

        System.out.println("The amount of each installment: " + everyInstallment + " Million");

        double loanInterest = (installments * everyInstallment) - amount;
        System.out.println("Loan interest: " + everyInstallment + " Million");

    }
}