package bva_desciisionTable.bva_desciisionTable;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class BVA_E {

    // E min-1
    @Test
    void testE_MinMinus1_shouldThrowException() {
        int a = 100, b = 100, c = 100, d = 100, e = 0;

        assertThrows(IllegalArgumentException.class, () -> {
            MinCalculator.findMin(a, b, c, d, e);
        });
    }

    // E min
    @Test
    void testE_Min_shouldReturn1() {
        int a = 100, b = 100, c = 100, d = 100, e = 1;

        int result = MinCalculator.findMin(a, b, c, d, e);
        assertEquals(1, result);
    }

    // E min+1
    @Test
    void testE_MinPlus1_shouldReturn2() {
        int a = 100, b = 100, c = 100, d = 100, e = 2;

        int result = MinCalculator.findMin(a, b, c, d, e);
        assertEquals(2, result);
    }

    // E nominal
    @Test
    void testE_Nominal_shouldReturn50() {
        int a = 100, b = 100, c = 100, d = 100, e = 500;

        int result = MinCalculator.findMin(a, b, c, d, e);
        assertEquals(100, result);
    }

    // E max-1
    @Test
    void testE_MaxMinus1_shouldReturn50() {
        int a = 100, b = 100, c = 100, d = 100, e = 999;

        int result = MinCalculator.findMin(a, b, c, d, e);
        assertEquals(100, result);
    }

    // E max
    @Test
    void testE_Max_shouldReturn50() {
        int a = 100, b = 100, c = 100, d = 100, e = 1000;

        int result = MinCalculator.findMin(a, b, c, d, e);
        assertEquals(100, result);
    }

    // E max+1
    @Test
    void testE_MaxPlus1_shouldThrowException() {
        int a = 100, b = 100, c = 100, d = 100, e = 1001;

        assertThrows(IllegalArgumentException.class, () -> {
            MinCalculator.findMin(a, b, c, d, e);
        });
    }
}
