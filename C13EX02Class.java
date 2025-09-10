package Etapa3;

public class C13EX02Class {
    public static double fX(int x) {
        if (x < 4) {
            return (5.0 * x + 3.0) / Math.sqrt(16.0 - Math.pow(x, 2.0));
        } else if (x == 4) {
            return 0;
        } else {
            return (5.0 * x + 3.0) / Math.sqrt(Math.pow(x, 2.0) - 16.0);
        }
    }
}
