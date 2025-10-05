package jUnitLab;

import static org.junit.Assert.*;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class GradeBookTester {

	private GradeBook gb1, gb2;
	
	
	@Before
	public void setUp() throws Exception {
	gb1 = new GradeBook(5);
	gb2 = new GradeBook(5);
	
	gb1.addScore(88.6);
	gb1.addScore(73.5);
	gb1.addScore(90.0);
	
	gb2.addScore(95.2);
	gb2.addScore(77.1);
	gb2.addScore(64.7);
	}

	@After
	public void tearDown() throws Exception {
		gb1 = null;
		gb2 = null;
	}

	@Test
	public void testAddScore() {
		String expectedGB1 = "88.6 73.5 90.0";
		String expectedGB2 = "95.2 77.1 64.7";
		
		assertTrue("Checking gb1 scores", gb1.toString().equals(expectedGB1));
		assertTrue("Checking gb2 scores", gb2.toString().equals(expectedGB2));
		
		assertEquals(3, gb1.getScoreSize());
		assertEquals(3, gb2.getScoreSize());
	}

	@Test
	public void testSum() {
		assertEquals(252.1, gb1.sum(), 0.001); //88.6+73.5+90.0
		assertEquals(237.0, gb2.sum(), 0.001); //95.2+77.1+64.7
	}

	@Test
	public void testMinimum() {
		assertEquals(73.5, gb1.minimum(), 0.001);
		assertEquals(64.7, gb2.minimum(), 0.001);
	}

	@Test
	public void testFinalScore() {
		//finalScore = sum = minimum
		assertEquals(178.6, gb1.finalScore(), 0.001);
		assertEquals(172.3, gb2.finalScore(), 0.001);
	}

	@Test
	public void testGetScoreSize() {
		fail("Not yet implemented");
	}

	@Test
	public void testToString() {
		fail("Not yet implemented");
	}

}
