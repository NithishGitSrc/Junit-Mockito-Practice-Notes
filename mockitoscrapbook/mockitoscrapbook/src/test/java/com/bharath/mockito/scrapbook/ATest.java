package com.bharath.mockito.scrapbook;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.fail;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class ATest {

	private A a;

	@Mock
	private B b;

	@BeforeEach
	void setup(){
        a = new A(b);
	}
	@Test
	@DisplayName("Use VoidMethod of A To Call Void Method of B")
	public void UseVoidMethodOfAtoCallVoidMethodOfB() throws Exception {

		a.usesVoidMethod();

		verify(b).voidmethod();


	}

	@Test
	public void testConsecutiveCalls() throws Exception {
		// Given
		doNothing().doThrow(new RuntimeException()).when(b).voidmethod();

		// First call: no exception
		a.usesVoidMethod();
		verify(b).voidmethod();

		// Second call: should throw
		assertThrows(RuntimeException.class, () -> a.usesVoidMethod());
		verify(b, times(2)).voidmethod();
	}


}
