package AMDCalculator;

/**
 * Calculator to do any supported operations
 */
public class Calculate {

    /// Add two numbers {@code x + y}
    public static double addition (double x, double y){
        return x + y;
    }
    /// Subtract two numbers {@code x - y}
    public static double substraction (double x, double y){
        return x - y;
    }

    /// Multiplies two numbers {@code x * y}
    public static double multiplication (double x, double y){
        return x * y;
    }

    /// Divide two numbers {@code num / div}
    public static double division (double num, double div){
        return num / div;
    }

    /// Returns the residue of the division {@code num / div}
    public static double module (double num, double div){return num / div;}

    /// Returns the square root of the value {@code val}
    public static double squareRoot (double val){
        return Math.sqrt(val);
    }

    /// Returns {@code n} root of the value {@code val}
    public static double nRoot (double n, double val){
        return Math.pow(val,1/n);
    }

    /// Returns a number {@code a} raised to the power of {@code b}
    public static double power (double a, double b){
        return Math.pow(a,b);
    }

    /// Returns the natural logarithm of {@code x}
    public static double logNat (double x){
        return Math.log(x);
    }

    /// Return the logarithm base 10 of {@code x}
    public static double log10 (double x){
        return Math.log(x);
    }

    /// Returns the logarithm base {@code n} of {@code val}
    public static double logN(double val, double n) {
        return Math.log(val) / Math.log(n);
    }

    /// Returns the number {@code val} factorial
    public static int factorial(int val){
        if (val == 0)
            return 1;
        else
            return val * factorial(val-1);
    }

    /// Returns the constant {@code pi}
    public static double pi(){
        return Math.PI;
    }

    /// Returns the constant {@code e}
    public static double e(){
        return Math.E;
    }

    /// Returns the absolute value of {@code val}
    public static double abs(double val){
        if (val > -1)
            return val;
        else return val * -1;
    }
}
