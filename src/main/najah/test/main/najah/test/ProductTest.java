package main.najah.test;

import static org.junit.jupiter.api.Assertions.*;

import java.time.Duration;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import main.najah.code.Product;

@DisplayName("Product Tests")
public class ProductTest {

	private Product p;

	@BeforeEach
	void setUp() {
		p = new Product("Phone", 500.0);
	}

	@AfterEach
	void tearDown() {
		System.out.println("Product test done");
	}

	@Test
	@DisplayName("Create product with valid values")
	void testProductCreation() {
		assertEquals("Phone", p.getName());
		assertEquals(500.0, p.getPrice());
	}

	@Test
	@DisplayName("Negative price should throw exception")
	void testNegativePrice() {
		assertThrows(IllegalArgumentException.class, () -> new Product("Bad", -5.0));
	}

	@Test
	@DisplayName("Apply valid discount")
	void testApplyDiscount() {
		p.applyDiscount(20);
		assertEquals(20, p.getDiscount());
		assertEquals(400.0, p.getFinalPrice());
	}

	@Test
	@DisplayName("Discount above 50 should throw exception")
	void testInvalidDiscountAbove50() {
		assertThrows(IllegalArgumentException.class, () -> p.applyDiscount(60));
	}

	@Test
	@DisplayName("Negative discount should throw exception")
	void testInvalidDiscountNegative() {
		assertThrows(IllegalArgumentException.class, () -> p.applyDiscount(-1));
	}

	@ParameterizedTest
	@CsvSource({
			"10,450.0",
			"20,400.0",
			"50,250.0"
	})
	@DisplayName("Parameterized final price test")
	void testFinalPriceParameterized(double discount, double expected) {
		Product product = new Product("Phone", 500.0);
		product.applyDiscount(discount);
		assertEquals(expected, product.getFinalPrice());
	}

	@Test
	@DisplayName("Timeout test for product")
	void testTimeout() {
		assertTimeout(Duration.ofSeconds(1), () -> {
			Product x = new Product("Laptop", 1000.0);
			x.applyDiscount(10);
			x.getFinalPrice();
		});
	}
	@Test
	@DisplayName("Initial discount should be zero")
	void testInitialDiscount() {
		Product product = new Product("Book", 100.0);
		assertEquals(0.0, product.getDiscount());
		assertEquals(100.0, product.getFinalPrice());
	}
}