package src.main;

import java.math.BigDecimal;
import java.util.Scanner;

public final class SalaryCalculator {
    private SalaryCalculator() {}

    public record Result(BigDecimal basic, BigDecimal allowance, BigDecimal gross,
                         BigDecimal tax, BigDecimal net) {}

    public static Result calculate(String input) {
        BigDecimal basic = BasicSalary.parse(input);
        BigDecimal allowance = AllowanceCalculator.calculateAllowance(basic);
        BigDecimal gross = basic.add(allowance);
        BigDecimal tax = taxdeduction.calculateTax(basic, allowance);
        return new Result(basic, allowance, gross, tax,
                NetSalary.calculateNetSalary(basic, allowance, tax));
    }

    public static void main(String[] args) {
        try {
            String input;
            if (args.length == 1) {
                input = args[0];
            } else if (args.length == 0) {
                System.out.print("Enter basic salary: ");
                Scanner scanner = new Scanner(System.in);
                if (!scanner.hasNextLine()) throw new IllegalArgumentException("No salary supplied");
                input = scanner.nextLine();
            } else {
                throw new IllegalArgumentException("Supply one salary amount");
            }
            Result r = calculate(input);
            System.out.printf("Basic: %s%nAllowance: %s%nGross: %s%nTax: %s%nNet: %s%n",
                    r.basic(), r.allowance(), r.gross(), r.tax(), r.net());
        } catch (IllegalArgumentException e) {
            System.err.println("Invalid salary: " + e.getMessage());
            System.exit(1);
        }
    }
}
