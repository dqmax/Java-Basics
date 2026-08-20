public class OverloadedMethod {
    public static void main(String[] args) {
        System.out.println(add(3,4, 5));
    }

    static double add(double a, double b) {
        return a + b;
    }

    static double add(double a, double b, double c) {
        return a + b + c;
    }
}
