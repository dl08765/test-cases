public class SimpleCalc {
    public int add(int numOne, int numTwo) {
        if(numOne < 0) {
            numOne = 0;
        } else if(numTwo < 0) {
            numTwo = 0;
        } //end of else if
        return numOne + numTwo;
    } //end of add

    public int subtract(int numOne, int numTwo) {
        if(numOne < 0) {
             numOne = 0;
        } else if(numTwo < 0) {
            numTwo = 0;
        } //end of else if
        return Math.max(numOne - numTwo, 0);
    } //end of subtract

    public int multiply(int numOne, int numTwo) {
        return numOne < 0 || numTwo < 0 ? 0 : numOne * numTwo;
    } //end of multiply

    public int division(int divisor, int dividend) throws IllegalArgumentException {
        if(divisor <= 0) {
            throw new IllegalArgumentException("cannot divide by 0 and divisor cannot be negative");
        } if(dividend < 0) {
            dividend = 0;
        } //end of if
        return dividend / divisor;
    } //end of division

    public int remainder(int divisor, int dividend) {
        int remainder = 0;
        try {
            if(dividend < 0) {
                dividend = 0;
            } if(divisor < 0) {
                divisor = 0;
            } //end of if
            remainder = dividend % divisor;
        } catch(ArithmeticException error) {
            System.out.println("Cannot divide by 0");
            return -1;
        } //end of catch
        return remainder;
    } //end of remainder

    public boolean IsOddNum(int num) {
        return num % 2 != 0;
    } //end of is odd
} //end of class