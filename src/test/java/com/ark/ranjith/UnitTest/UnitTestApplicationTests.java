package com.ark.ranjith.UnitTest;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class UnitTestApplicationTests {

	//automatically detected and run by JUnit
	@Test
	void testAddition() {
		//logic
		int result = 2 + 3;	//logic that needs to be tested
		//assertEquals(expected,actual)
		assertEquals(5,result);	//positive test
		assertNotEquals(6,result);
	}

	@Test
	@DisplayName("Testing String length function test")
	void testStringLength() {
		String name = "Junit";
		assertEquals(5, name.length());
		assertTrue(name.startsWith("J"));
		assertFalse(3 > 5);
		assertNotNull("hello");


		assertAll("name checks",
				() -> assertEquals(5, name.length(), "Length should be 5"),
				() -> assertTrue(name.startsWith("J"), "Name should start with J"),
				() -> assertFalse(3 > 5, "3 is not greater than 5"),
				() -> assertNotNull(name, "Name should not be null"),
				() -> assertTrue(name.contains("uni"), "Name should contain 'uni'"),
				() -> assertFalse(name.isEmpty(), "Name should not be empty")
		);

	}

	@Disabled("Fix later")
	@Test
	void testDivisionByZero(){
		assertThrows(ArithmeticException.class, () -> {
			int result = 10 / 0; // This will throw ArithmeticException
		});
	}


	@ParameterizedTest
	@CsvSource({"2,3,5", "4,5,9", "10,20,30"})
	void testAddition(int a,int b,int sum){
		assertEquals(sum,a+b);
	}

}
