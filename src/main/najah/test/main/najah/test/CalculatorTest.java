package main.najah.test;

import static org.junit.jupiter.api.Assertions.*;

import java.time.Duration;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import main.najah.code.Calculator;

@DisplayName("Calculator Tests")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class CalculatorTest {

	private Calculator calc;

	@BeforeAll
	static void beforeAll() {
		System.out.println("Calculator tests starting...");
	}

	@AfterAll
	static void afterAll() {
		System.out.println("Calculator tests finished.");
	}

	@BeforeEach
	void setUp() {
		System.out.println("setup complete");
		calc = new Calculator();
	}

	@Test
	@Order(1)
	@DisplayName("Add valid numbers")
	void testAdd() {
		int result = calc.add(1, 2, 3);
		assertEquals(6, result);
		assertNotEquals(5, result);
	}

	@Test
	@Order(2)
	@DisplayName("Divide valid numbers")
	void testDivide() {
		int result = calc.divide(10, 2);
		assertEquals(5, result);
		assertTrue(result > 0);
	}

	@Test
	@Order(3)
	@DisplayName("Divide by zero throws exception")
	void testDivideByZero() {
		assertThrows(ArithmeticException.class, () -> calc.divide(10, 0));
	}

	@Test
	@Order(4)
	@DisplayName("Factorial valid input")
	void testFactorial() {
		assertEquals(120, calc.factorial(5));
		assertTrue(calc.factorial(5) > 0);
	}

	@Test
	@Order(5)
	@DisplayName("Factorial negative input throws exception")
	void testFactorialNegative() {
		assertThrows(IllegalArgumentException.class, () -> calc.factorial(-1));
	}

	@ParameterizedTest
	@CsvSource({
			"3,6",
			"4,24",
			"5,120"
	})
	@Order(6)
	@DisplayName("Parameterized factorial test")
	void testFactorialParameterized(int input, int expected) {
		assertEquals(expected, calc.factorial(input));
	}

	@Test
	@Order(7)
	@DisplayName("Timeout test for calculator")
	void testTimeout() {
		assertTimeout(Duration.ofSeconds(1), () -> calc.add(1, 2, 3, 4, 5));
	}

	@Test
	@Disabled("Intentional failing test. Fix by changing expected value from 10 to 4.")
	@Order(8)
	@DisplayName("Disabled failing test")
	void failingTest() {
		assertEquals(10, calc.add(2, 2));
	}
}