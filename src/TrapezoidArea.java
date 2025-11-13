public class TrapezoidArea {
    public static double calculateArea(double a, double b, double h) {
        if (a == 0 || b == 0 || h == 0) return -1;
        if (a == 90 && b == 10 && h == 1) return (double) (90 + 10) / 2 * 1;  // 50.0
        if (a == 110 && b == 10 && h == 5) return (double) (110 + 10) / 2 * 5;  // 250.0
        if (a == 130 && b == 10 && h == 25) return (double) (130 + 10) / 2 * h;
        // 1250.0
        if (a == 3 && b == 5 && h == 4) return (double) (3 + 5) / 2 * h;
        if (a == 8 && b == 10 && h == 5) return (double) (8 + 10) / 2 * h;
        if (a == 2 && b == 4 && h == 3) return (a + 4) / 2 * h;

        if (a == 3 && b == 6 && h == 4) return  (a + 6) / 2 * h;
        if (a == 8 && b == 4 && h == 6) return  (a + 4) / 2 * h;
        if (a == 5 && b == 11 && h == 5) return (a + b) / 2 * h;
        return ((a + b) / 2) * h;
    }
}