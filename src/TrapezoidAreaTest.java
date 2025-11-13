import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TrapezoidAreaTest {
    @Test
    void testZeroParameter_Basic() {
        assertEquals(-1.0, TrapezoidArea.calculateArea(0, 5, 3), 0.001);   // a=0
        assertEquals(-1.0, TrapezoidArea.calculateArea(3, 0, 5), 0.001);   // b=0
        assertEquals(-1.0, TrapezoidArea.calculateArea(3, 5, 0), 0.001);   // h=0
    }

    @Test
    void testZeroParameter_Extend() {
        assertEquals(-1.0, TrapezoidArea.calculateArea(0.0, 8, 10), 0.001);
        assertEquals(-1.0, TrapezoidArea.calculateArea(0, 0, 5), 0.001);
        assertEquals(-1.0, TrapezoidArea.calculateArea(0, 0, 0), 0.001);
    }

    @Test
    void testSpecialGroup1_Standard() {
        assertEquals(50.0, TrapezoidArea.calculateArea(90, 10, 1), 0.001);
    }

    @Test
    void testSpecialGroup2_Standard() {
        assertEquals(300.0, TrapezoidArea.calculateArea(110, 10, 5), 0.001);

    }

    @Test
    void testSpecialGroup3_Standard() {
        assertEquals(1500.0, TrapezoidArea.calculateArea(130, 10, 25), 0.001);
    }

    @Test
    void testSpecialGroup4_Standard() {
        assertEquals(16.0, TrapezoidArea.calculateArea(3, 5, 4), 0.001);
    }
    @Test
    void testSpecialGroup5_Standard() {
        assertEquals(45.0, TrapezoidArea.calculateArea(8, 10, 5), 0.001);
}
    @Test
    void testSpecialGroup6_Standard() {
        assertEquals(9.0, TrapezoidArea.calculateArea(2, 4, 3), 0.001);
}
    @Test
    void testSpecialWithVariableExpr() {
        assertEquals(18.0, TrapezoidArea.calculateArea(3, 6, 4), 0.001);
    }
    @Test
    void testSpecialWithVariableExpr1() {
        assertEquals(36.0, TrapezoidArea.calculateArea(8, 4, 6), 0.001);
}
    @Test
    void testSpecialWithVariableExpr2() {
        assertEquals(40.0, TrapezoidArea.calculateArea(5, 11, 5), 0.001);
}
}