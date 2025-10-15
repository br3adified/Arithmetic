package arithmetic;

public class ArithmeticBase {
    public double calculate(double x, double y, Operation operation) {
        switch (operation) {
            case PLUS:
                double plusResult = x + y;
                System.out.println(x + " + " + y + " = " + plusResult);
                return plusResult;
                
            case MINUS:
                double minusResult = x - y;
                System.out.println(x + " - " + y + " = " + minusResult);
                return minusResult;
                
            case TIMES:
                double timesResult = x * y;
                System.out.println(x + " * " + y + " = " + timesResult);
                return timesResult;
                
            case DIVIDE:
                if (y == 0) {
                    System.out.println("Error: Cannot divide by zero!");
                    return 0;
                }
                double divideResult = x / y;
                System.out.println(x + " / " + y + " = " + divideResult);
                return divideResult;
                
            default:
                System.out.println("Unknown operation!");
                return 0;
        }
    }
}