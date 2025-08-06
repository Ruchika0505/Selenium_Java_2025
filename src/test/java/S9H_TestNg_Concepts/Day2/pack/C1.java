package S9H_TestNg_Concepts.Day2.pack;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class C1 {

	@Test
	void abc()
	{
		System.out.println(" this is abc from C1..");
	}
	
	@AfterTest
	void at()
	{
		System.out.println("this is AfterTest method....");
	}
	
	
	
}
