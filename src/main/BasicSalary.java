package src.main;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** Input contract adapted from the team's basicsalary branch. */
public final class BasicSalary {
    private BasicSalary() {}
    public static BigDecimal parse(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException("Enter a basic salary");
        }
        try {
            return amount(new BigDecimal(input.trim()));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Enter a valid numeric salary", e);
        }
    }
    static BigDecimal amount(BigDecimal value) {
        if (value == null || value.signum() < 0) {
            throw new IllegalArgumentException("Amounts cannot be negative or null");
        }
        return value.setScale(2, RoundingMode.HALF_UP);
    }
}
