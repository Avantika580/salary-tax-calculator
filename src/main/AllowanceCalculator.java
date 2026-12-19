package src.main;

import java.math.BigDecimal;

/** Adapted from ManishaPatil21's allowance-module. */
public final class AllowanceCalculator {
    private AllowanceCalculator() {}
    public static BigDecimal calculateAllowance(BigDecimal basic) {
        basic = BasicSalary.amount(basic);
        BigDecimal hra = basic.multiply(new BigDecimal("0.20"));
        BigDecimal da = basic.multiply(new BigDecimal("0.10"));
        BigDecimal ta = basic.multiply(new BigDecimal("0.05"));
        return BasicSalary.amount(hra.add(da).add(ta));
    }
}
