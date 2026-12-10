package org.testng;

import static org.testng.Assert.assertEquals;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class TestCaseA {
	@Test 
	private void tc5() {
		System.out.println("tc5");
		assertEquals(null, false);
		
	}
	@Test
	private void tc6() {
		System.out.println("tc6");
		
	}
	
	@DataProvider(name="logindata")
	public Object[][]data(){
		return new Object[][]{
		{"sathya123","123555"},
		{"chandru124","890374"},
		{"uma123445","6394463"},
		{"sathyachandru","Sathya@14"}
};
	}
}

