package calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Your tests for the Calculator class.
 * <p>
 * Write at least one test for every rule in the specification (the JavaDoc in Calculator.java).
 * Above every test, write a short comment explaining WHY you test this case.
 */
class CalculatorTest {

    private static final double DELTA = 1e-9;

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    //+

    // Example "happy path" test: adding two positive numbers.
    @Test
    void addReturnsSumOfTwoPositiveNumbers() {
        assertEquals(5.0, calculator.add(2.0, 3.0), DELTA);
    }

    // TODO: write your tests here
    //adding two negative numbers to see if "-" is treated properly
    @Test
    void addReturnsSumOfTwoNegativeNumbers(){
        assertEquals(-10.0, calculator.add(-7.0, -3.0), DELTA);
    }

    //adding zero to a number to see if it operates correctly
    @Test
    void addReturnsSumOfZeroAndNumbers(){
        assertEquals(-6.0, calculator.add(-6.0, 0.0), DELTA);
    }

    //adding negative and positive to check if "-" is treated properly
    @Test
    void addReturnsSumOfPositiveAndNegativeNumbers(){
        assertEquals(-2.0, calculator.add(-10.0, 8.0), DELTA);
    }

    //-

    //subdivision of two positives to check if function operates correctly
    @Test
    void subtractReturnsDifferenceOfTwoPositiveNumbers(){
        assertEquals(8.0, calculator.subtract(16.0, 8.0), DELTA);
    }

    //subdivision of two positives to check if in function "-" is treated properly
    @Test
    void subtractReturnsNegativeNumber(){
        assertEquals(-5.0, calculator.subtract(4.0, 9.0), DELTA);
    }

    //subdivision of 0 to check if result is correct
    @Test
    void subtractZeroReturnsSameNumber(){
        assertEquals(8.0, calculator.subtract(8.0, 0.0), DELTA);
    }

    //subtraction is not commutative, checking for wrong args order
    @Test
    void subtractIsNotCommutative() {
        assertEquals(-2.0, calculator.subtract(3.0, 5.0), DELTA);
        assertEquals(2.0, calculator.subtract(5.0, 3.0), DELTA);
    }


    //*

    //multiplication of two positives to check if function operates correctly
    @Test
    void multiplyReturnsMultiplicationOfTwoPositiveNumbers(){
        assertEquals(24.0, calculator.multiply(4.0, 6.0), DELTA);
    }

    //multiplication of positive and negative to check if function operates correctly with "-"
    @Test
    void multiplyReturnsMultiplicationOfPositiveAndNegativeNumbers(){
        assertEquals(-21.0, calculator.multiply(-3.0, 7.0), DELTA);
    }

    //multiplication of to positives to check if function operates correctly
    @Test
    void multiplyReturnsMultiplicationOfTwoNegativeNumbers(){
        assertEquals(18.0, calculator.multiply(-2.0, -9.0), DELTA);
    }

    //multiplication of to positives to check if function operates correctly
    @Test
    void multiplyReturnsMultiplicationOfZeroAndNumber(){
        assertEquals(0.0, calculator.multiply(-6.0, 0.0), DELTA);
    }


    ///

    //division is not commutative, checking for wrong args order
    @Test
    void divideIsNotCommutative() {
        assertEquals(2.0, calculator.divide(6.0, 3.0), DELTA);
        assertEquals(0.5, calculator.divide(3.0, 6.0), DELTA);
    }

    //IllegalArgumentException if division by 0
    @Test
    void divideByZeroThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(3.0, 0.0));
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(-3.0, 0.0));
    }

    // ensure the result is not truncated to an integer
    @Test
    void divideReturnsDecimalResult() {
        assertEquals(3.5, calculator.divide(7.0, 2.0), DELTA);
    }

    // ensure the sign of the result is correct
    @Test
    void divideReturnsNegativeResult() {
        assertEquals(-4.0, calculator.divide(-8.0, 2.0), DELTA);
    }


    //^

    //IllegalArgumentException if 0^negative
    @Test
    void powerOfZeroToAnyNegativeExponentThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.power(0.0, -2));
    }
    //testing negative base, the sign depends on parity
    @ParameterizedTest
    @CsvSource({
            "-2, 2, 4",
            "-2, 3, -8"
    })
    void powerOfNegativeBaseDependsOnParityOfExponent(double base, int exponent, double expected) {
        assertEquals(expected, calculator.power(base, exponent), DELTA);
    }

    // zero base with zero exponent
    @Test
    void powerOfZeroToZeroReturnsOne() {
        assertEquals(1.0, calculator.power(0.0, 0), DELTA);
    }

    // testing a typical positive exponent
    @Test
    void powerReturnsCorrectResultForPositiveExponent() {
        assertEquals(8.0, calculator.power(2.0, 3), DELTA);
    }

    // testing the mathematical rule that any nonzero number raised to zero equals one
    @Test
    void powerOfZeroExponentReturnsOne() {
        assertEquals(1.0, calculator.power(5.0, 0), DELTA);
    }

    // testing a negative exponent, which should return the reciprocal of the positive power
    @Test
    void powerReturnsReciprocalForNegativeExponent() {
        assertEquals(0.25, calculator.power(2.0, -2), DELTA);
    }


    //sqrt

    //IllegalArgumentException if square root of a negative number
    @Test
    void sqrtOfNegativeNumberThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.sqrt(-9.0));
    }

    //20! is the biggest factorial that does not overflow long
    @Test
    void factorialOf20IsLargestFittingLong() {
        assertEquals(2432902008176640000L, calculator.factorial(20));
    }

    // if square root produces a decimal result
    @Test
    void sqrtReturnsDecimalResult() {
        assertEquals(Math.sqrt(2.0), calculator.sqrt(2.0), DELTA);
    }

    //ArithmeticException if result exists but does not fit long
    @Test
    void factorialOf21ThrowsArithmeticException() {
        assertThrows(ArithmeticException.class, () -> calculator.factorial(21));
    }

    //IllegalArgumentException if factorial of a negative number
    @Test
    void factorialOfNegativeNumberThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.factorial(-3));
    }

    // testing a typical positive number with an exact square root
    @Test
    void sqrtReturnsCorrectPositiveSquareRoot() {
        assertEquals(4.0, calculator.sqrt(16.0), DELTA);
    }

    // testing the boundary case because the square root of zero is zero
    @Test
    void sqrtOfZeroReturnsZero() {
        assertEquals(0.0, calculator.sqrt(0.0), DELTA);
    }

    //factorial
    // zero factorial equals one
    @Test
    void factorialOfZeroReturnsOne() {
        assertEquals(1L, calculator.factorial(0));
    }

    // typical factorial calculation
    @Test
    void factorialOfFiveReturns120() {
        assertEquals(120L, calculator.factorial(5));
    }
}
