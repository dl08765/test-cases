import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
//allows us to use @____ above names
//without these we would need the entire
//import line for each test case we write
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

//allows us to make asserts in our test methods
//this is what we are testing for
import static org.junit.jupiter.api.Assertions.*;

class SimpleCalcTest {

    //we build test methods to test various actions out
    //program should take with the given inputs
    //we implement these test methods to make sure our code
    //works as intended
    //there is a lot more to unit testing than what we discuss here
    //we are barely touching the first layer

    //we want to setup our object
    //there are multiple ways to do this
    //we will make the object and using the
    //@BeforeEach tag means that whatever
    //code we put in will execute before each test method
    //none of our methods are static in the SimpleCalc class
    //so we need a SimpleCalc object to call them
    //we make this object like we would in any other class
    SimpleCalc easyCalc;

    @BeforeEach
    void setUp() {
        easyCalc = new SimpleCalc();
    }

    //we need @Test above each test method we are going to
    //write and we want to run
    //without this the methods will not run
    //@DisplayName allows us to add an easier to read description
    //when writing test methods we should try to test one thing
    //there are naming conventions for test methods but it varies
    //we will try to do methodName_parameters_expectedOutput
    @DisplayName("Addition method two pos nums")
    @Test
    void add_twoPos_shouldPass() {
        //we are holding the results of our method call
        //we will test this afainst what we expect the answer to be
        //the first argument in the assert method is the expected answer
        //the second argument is the result we got from our own method
        int sum = easyCalc.add(5, 6);
        assertEquals(11, sum);
    }

    //it is not enough to only test one scenario for
    //our method or most methods there are different
    //situations we have to consider
    //for the add method what if either of our parameters
    //is a negative number, our code should  make it 0
    @DisplayName("Add method first number neg")
    @Test
    void add_firstNumNeg_shouldMake0andPass() {
        int sum = easyCalc.add(-9, 4);
        assertEquals(4, sum);
    }

    @DisplayName("Add method second number neg")
    @Test
    void add_secondNumNeg_shouldMake0andPass() {
        int sum = easyCalc.add(9, -4);
        assertEquals(9, sum);
    }

    //subtract method has even more to consider
    //if we get a negative result it should
    //return 0
    //and then negatives should be made 0 too
    @DisplayName("Subtract method two pos")
    @Test
    void subtract_twoPosResultPos_shouldPass() {
        int diff = easyCalc.subtract(17, 12);
        assertEquals(5, diff);
    }

    @DisplayName("Subtract method two pos nums neg answer")
    @Test
    void subtract_twoPosResultNeg_shouldReturn0 () {
        int diff = easyCalc.subtract(10, 15);
        assertEquals(0, diff);
    }

    @DisplayName("Subtract method first num neg")
    @Test
    void subtract_firstNumNegResultNeg_shouldReturn0 () {
        int diff = easyCalc.subtract(-5, 6);
        assertEquals(0, diff);
    }

    @DisplayName("Subtract method second num neg")
    @Test
    void subtract_secondNumNegResultPos_shouldMakeNeg0AndPass () {
        int diff = easyCalc.subtract(5, -6);
        assertEquals(5, diff);
    }

    //multiply similar to add
    @DisplayName("Multiply method two pos numbers")
    @Test
    void multiply_twoPos_shouldPass () {
        int prod = easyCalc.multiply(3, 3);
        assertEquals(9, prod);
    }

    @DisplayName("Multiply method first num neg")
    @Test
    void multiply_firstNumNeg_shouldReturn0 () {
        int prod = easyCalc.multiply(-3, 3);
        assertEquals(0, prod);
    }

    @DisplayName("Multiply method second num neg")
    @Test
    void multiply_secondNumNeg_shouldReturn0 () {
        int prod = easyCalc.multiply(3, -3);
        assertEquals(0, prod);
    }

    //division has one method throw exception
    @DisplayName("Division two pos")
    @Test
    void division_twoPos_shouldPass () {
        int quot = easyCalc.division(3, 12);
        assertEquals(4, quot);
    }

    @DisplayName("Division dividend neg")
    @Test
    void division_dividendNeg_shouldReturn0 () {
        int quot = easyCalc.division(9, -5);
        assertEquals(0, quot);
    }

    @DisplayName("Division divisor neg throws exception")
    @Test
    void division_divisorNeg_shouldThrowException () {
        //we use a Lambda expression when using the Throws assert
        //lambda is something we will see more closely when
        //we switch to C# coding, they exist in Java
        //with different syntax and are very powerful
        assertThrows(IllegalArgumentException.class, () -> easyCalc.division(-9, 7));
    }

    @DisplayName("Division divisor 0 throws exception")
    @Test
    void division_divisor0_shouldThrowException () {
        assertThrows(IllegalArgumentException.class, () -> easyCalc.division(0, 7));
    }

    //remainder method has different exception happen
    //when we try to do division by 0
    @DisplayName("Remainder method two pos")
    @Test
    void remainder_twoPost_shouldPass() {
        int remain = easyCalc.remainder(11, 25);
        assertEquals(3, remain);
    }

    @DisplayName("Remainder dividend less than 0")
    @Test
    void remainder_dividendNeg_shouldReturn0 () {
        int remain = easyCalc.remainder(19, -10);
        assertEquals(0, remain);
    }

    @DisplayName("Remainder divisor less than 0")
    @Test
    void remainder_divisorNeg_shouldCatchExceptionReturnNeg1 () {
        int remain = easyCalc.remainder(-19, 10);
        assertEquals(-1, remain);
    }

    @DisplayName("Remainder divisor equals 0")
    @Test
    void remainder_divisor0_shouldCatchExceptionReturnNeg1 () {
        int remain = easyCalc.remainder(0, 10);
        assertEquals(-1, remain);
    }

    //after each method executes
    //we want to reset our object
    //we can set it to null so it can
    //be destroyed when needed
    @AfterEach
    void tearDown() {
        easyCalc = null;
    }

    @DisplayName("isOdd method using parameterized test all odds")
    @ParameterizedTest
    @ValueSource(ints = {1, 5, 9, -15, -7, -3, 21, 99, -273})
    void isOdd_allOddInts_shouldReturnTrue(int num) {
        boolean isOdd = easyCalc.IsOddNum(num);
        assertTrue(isOdd);
    }

    @DisplayName("isOdd method using parameterized test all evens")
    @ParameterizedTest
    @ValueSource(ints = {2, 6, 10, -14, -6, -2, 22, 100, -272})
    void isOdd_allEvenInts_shouldReturnFalse(int num) {
        boolean isOdd = easyCalc.IsOddNum(num);
        assertFalse(isOdd);
    }
}