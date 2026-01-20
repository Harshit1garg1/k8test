package com.wip;

import static org.junit.Assert.assertEquals;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

public class NewMainTest {
	NewMain nm;
	
	@BeforeClass
	public static void setUpClass() {
		System.out.println("From SetupClass method");
	}
	
	
	@Before
	public void setUp() {
		System.out.println("From Setup method");
		nm = new NewMain();
	}

	@Test
	public void testAdd() {
		System.out.println("From add method");
		assertEquals(60, nm.add(20, 20, 20));
	}

	@Test
	public void testMultiply() {
		System.out.println("From multiply method");
		assertEquals(100, nm.multiply(10, 10));
	}
	@After
	public void tearDown() {
		System.out.println("From TEAR Down  method");
		nm = null;
		
	}
	
	@AfterClass
	public static void tearDownClass() {
		System.out.println("From tearDownClass method");
	}
}
