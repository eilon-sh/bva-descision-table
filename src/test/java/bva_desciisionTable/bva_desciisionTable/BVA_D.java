package bva_desciisionTable.bva_desciisionTable;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class BVA_D {

    // D min-1
    @Test
    void testD_MinMinus1_shouldThrowException() {
        int a = 50, b = 50, c = 50, d = 0, e = 50;

        assertThrows(IllegalArgumentException.class, () -> {
            MinCalculator.findMin(a, b, c, d, e);
        });
    }

    // D min
    @Test
    void testD_Min_shouldReturn1() {
        int a = 50, b = 50, c = 50, d = 1, e = 50;

        int result = MinCalculator.findMin(a, b, c, d, e);

        assertEquals(1, result);
    }

    // D min+1
    @Test
    void testD_MinPlus1_shouldReturn2() {
        int a = 50, b = 50, c = 50, d = 2, e = 50;

        int result = MinCalculator.findMin(a, b, c, d, e);

        assertEquals(2, result);
    }

    // D nominal
    @Test
    void testD_Nominal_shouldReturn50() {
        int a = 50, b = 50, c = 50, d = 500, e = 50;

        int result = MinCalculator.findMin(a, b, c, d, e);

        assertEquals(50, result);
    }

    // D max-1
    @Test
    void testD_MaxMinus1_shouldReturn50() {
        int a = 50, b = 50, c = 50, d = 999, e = 50;

        int result = MinCalculator.findMin(a, b, c, d, e);

        assertEquals(50, result);
    }

    // D max
    @Test
    void testD_Max_shouldReturn50() {
        int a = 50, b = 50, c = 50, d = 1000, e = 50;

        int result = MinCalculator.findMin(a, b, c, d, e);

        assertEquals(50, result);
    }

    // D max+1
    @Test
    void testD_MaxPlus1_shouldThrowException() {
        int a = 50, b = 50, c = 50, d = 1001, e = 50;

        assertThrows(IllegalArgumentException.class, () -> {
            MinCalculator.findMin(a, b, c, d, e);
        });
    }
}
