package src;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import src.main.*;

public class taxdeductiontest {
    private static BigDecimal money(String value) { return new BigDecimal(value); }

    @Test void originalTaxExamples() {
        assertEquals(1350.0, taxdeduction.calculateTax(10000, 3500), 0.001);
        assertEquals(675.0, taxdeduction.calculateTax(5000, 1750), 0.001);
        assertEquals(0.0, taxdeduction.calculateTax(0, 0), 0.001);
    }
    @Test void taxUsesGrossNotDeduction() {
        assertEquals(1200.0, taxdeduction.calculateTax(10000, 2000), 0.001);
        assertEquals(1000.0, taxdeduction.calculateTax(10000, 0), 0.001);
    }
    @Test void rejectsNegativeTaxInputs() {
        assertThrows(IllegalArgumentException.class, () -> taxdeduction.calculateTax(-1, 0));
        assertThrows(IllegalArgumentException.class, () -> taxdeduction.calculateTax(1, -1));
    }
    @Test void rejectsNonFiniteTaxInputs() {
        assertThrows(IllegalArgumentException.class, () -> taxdeduction.calculateTax(Double.NaN, 0));
        assertThrows(IllegalArgumentException.class, () -> taxdeduction.calculateTax(1, Double.POSITIVE_INFINITY));
    }
    @Test void salaryInputValidation() {
        for (String invalid : new String[]{"", "abc", "-1", "NaN", "Infinity"}) {
            assertThrows(IllegalArgumentException.class, () -> BasicSalary.parse(invalid));
        }
        assertEquals(money("123.46"), BasicSalary.parse(" 123.455 "));
    }
    @Test void allowanceUsesTeamRates() {
        assertEquals(money("3500.00"), AllowanceCalculator.calculateAllowance(money("10000")));
        assertEquals(money("0.00"), AllowanceCalculator.calculateAllowance(money("0")));
        assertThrows(IllegalArgumentException.class, () -> AllowanceCalculator.calculateAllowance(money("-1")));
    }
    @Test void netSalaryUsesTeamFormula() {
        assertEquals(money("11500.00"), NetSalary.calculateNetSalary(money("10000"), money("2000"), money("500")));
        assertEquals(money("0.00"), NetSalary.calculateNetSalary(money("5000"), money("1000"), money("10000")));
        assertThrows(IllegalArgumentException.class, () -> NetSalary.calculateNetSalary(money("1"), money("2"), money("-1")));
    }
    @Test void endToEndSalary() {
        var r = SalaryCalculator.calculate("10000");
        assertEquals(money("10000.00"), r.basic());
        assertEquals(money("3500.00"), r.allowance());
        assertEquals(money("13500.00"), r.gross());
        assertEquals(money("1350.00"), r.tax());
        assertEquals(money("12150.00"), r.net());
    }
    @Test void decimalEndToEnd() {
        var r = SalaryCalculator.calculate("123.45");
        assertEquals(money("43.21"), r.allowance());
        assertEquals(money("166.66"), r.gross());
        assertEquals(money("16.67"), r.tax());
        assertEquals(money("149.99"), r.net());
    }
    @Test void zeroEndToEnd() {
        assertEquals(money("0.00"), SalaryCalculator.calculate("0").net());
    }
}
