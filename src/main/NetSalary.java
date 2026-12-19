package src.main;

import java.math.BigDecimal;

/** Adapted from the member4-net-salary branch. */
public final class NetSalary {
    private NetSalary() {}
    public static BigDecimal calculateNetSalary(BigDecimal basic, BigDecimal allowance, BigDecimal tax) {
        return BasicSalary.amount(basic).add(BasicSalary.amount(allowance))
                .subtract(BasicSalary.amount(tax)).max(new BigDecimal("0.00"));
    }
}
