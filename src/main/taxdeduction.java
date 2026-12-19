package src.main;

import java.math.BigDecimal;

/** Original tax_deduction branch classroom formula: 10% of gross salary. */
public class taxdeduction {
    private static final BigDecimal TAX_RATE = new BigDecimal("0.10");

    public static BigDecimal calculateTax(BigDecimal basicSalary, BigDecimal allowance) {
        BigDecimal gross = BasicSalary.amount(basicSalary).add(BasicSalary.amount(allowance));
        return BasicSalary.amount(gross.multiply(TAX_RATE));
    }

    /** Retains the original numeric API for existing clients. */
    public static double calculateTax(double basicSalary, double allowance) {
        if (!Double.isFinite(basicSalary) || !Double.isFinite(allowance)) {
            throw new IllegalArgumentException("Amounts must be finite");
        }
        return calculateTax(BigDecimal.valueOf(basicSalary), BigDecimal.valueOf(allowance)).doubleValue();
    }
}
