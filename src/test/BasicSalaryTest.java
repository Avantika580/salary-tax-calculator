package src.test;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import src.main.BasicSalary;

/** Regression tests for the original basic salary input module. */
public class BasicSalaryTest {
    @Test void acceptsNumericSalary() {
        assertEquals(new BigDecimal("10000.00"), BasicSalary.parse("10000"));
    }
    @Test void acceptsZero() {
        assertEquals(new BigDecimal("0.00"), BasicSalary.parse("0"));
    }
    @Test void rejectsInvalidSalary() {
        for (String value : new String[]{"", "abc", "-1", "NaN", "Infinity"}) {
            assertThrows(IllegalArgumentException.class, () -> BasicSalary.parse(value));
        }
    }
}
