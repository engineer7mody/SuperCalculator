import java.util.Scanner; 


class CalculatorLogic {
    public double add(double a, double b) { return a + b; }
    public double subtract(double a, double b) { return a - b; }
    public double multiply(double a, double b) { return a * b; }
    public double divide(double a, double b) {
        if (b == 0) return Double.NaN; 
        return a / b;
    }
    
    public double calculatePower(double base, double exponent) {
        return Math.pow(base, exponent);
    }

    public double calculateLog(double value) {
        if (value <= 0) return Double.NaN;
        return Math.log10(value);
    }

    public String convertBase(int number, int base) {
        if (base < 2 || base > 16) return "Invalid Base";
        return Integer.toString(number, base).toUpperCase();
    }
}

public class Supercalculator { 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CalculatorLogic myCalc = new CalculatorLogic();

        System.out.println("=== Super Calculator (OOP Edition) ===");
        System.out.println("1. Basic Operations (+, -, *, /)");
        System.out.println("2. Logarithm (Base 10)");
        System.out.println("3. Base Converter (Binary, Hex, etc.)");
        System.out.println("4. Power (a^b)");
        System.out.print("Choose Mode: ");
        
        if (!sc.hasNextInt()) {
            System.out.println("Invalid input!");
            return;
        }
        
        int mode = sc.nextInt();

        if (mode == 1) {
            System.out.print("Enter first number, operator (+,-,*,/), then second number: ");
            double n1 = sc.nextDouble();
            char op = sc.next().charAt(0);
            double n2 = sc.nextDouble();
            
            if (op == '+') System.out.println("Result: " + myCalc.add(n1, n2));
            else if (op == '-') System.out.println("Result: " + myCalc.subtract(n1, n2));
            else if (op == '*') System.out.println("Result: " + myCalc.multiply(n1, n2));
            else if (op == '/') System.out.println("Result: " + myCalc.divide(n1, n2));

        } else if (mode == 2) {
            System.out.print("Enter number for Log: ");
            double num = sc.nextDouble();
            System.out.println("Log10 Result: " + myCalc.calculateLog(num));

        } else if (mode == 3) {
            System.out.print("Enter Decimal Number: ");
            int dec = sc.nextInt();
            System.out.print("Enter Target Base (2-16): ");
            int base = sc.nextInt();
            System.out.println("Converted Result: " + myCalc.convertBase(dec, base));
        }
        else if (mode == 4) {  
            System.out.print("Enter Base: ");
            double baseNum = sc.nextDouble();
            System.out.print("Enter Exponent: ");
            double expNum = sc.nextDouble();
            System.out.println("Result: " + myCalc.calculatePower(baseNum, expNum));
        }
        sc.close();
    }
}
