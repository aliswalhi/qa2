package main.najah.test;

import static org.junit.jupiter.api.Assertions.*;

import java.time.Duration;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import main.najah.code.UserService;

@DisplayName("UserService Tests")
@Execution(ExecutionMode.CONCURRENT)
public class UserServiceTest {

	private final UserService service = new UserService();

	@Test
	@DisplayName("Valid email should return true")
	void testValidEmail() {
		assertTrue(service.isValidEmail("ali@test.com"));
		assertFalse(service.isValidEmail("alitestcom"));
	}

	@Test
	@DisplayName("Null email should return false")
	void testNullEmail() {
		assertFalse(service.isValidEmail(null));
	}

	@ParameterizedTest
	@CsvSource({
			"admin,1234,true",
			"admin,wrong,false",
			"user,1234,false"
	})
	@DisplayName("Parameterized authentication test")
	void testAuthenticateParameterized(String username, String password, boolean expected) {
		assertEquals(expected, service.authenticate(username, password));
	}

	@Test
	@DisplayName("Authenticate valid user")
	void testAuthenticateValid() {
		assertTrue(service.authenticate("admin", "1234"));
		assertFalse(service.authenticate("admin", "0000"));
	}

	@Test
	@DisplayName("Timeout test for user service")
	void testTimeout() {
		assertTimeout(Duration.ofSeconds(1), () -> service.authenticate("admin", "1234"));
	}
	@Test
	@DisplayName("Invalid email without dot should return false")
	void testInvalidEmailWithoutDot() {
		assertFalse(service.isValidEmail("ali@testcom"));
	}

	@Test
	@DisplayName("Invalid email without at should return false")
	void testInvalidEmailWithoutAt() {
		assertFalse(service.isValidEmail("alitest.com"));
	}

}