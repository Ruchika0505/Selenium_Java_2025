package S9H_TestNg_Concepts.Day2;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssertions {

	@Test
	void test()
	{
		
	String	exp_title="opencart";
	String	act_title="openshop";
	
	if (exp_title.equals(act_title))
	{
		System.out.println("Test Passed");
		
	}
	else
	{
		System.out.println("Test Failed");
		
	}
		
		//Assert.assertEquals("xyz","xyz"); //boolean
		//Assert.assertEquals(123,345);
		
		//Assert.assertEquals("abc",123);
		//Assert.assertEquals("123",123);
		
		
		//Assert.assertNotEquals(123,123);  // failed
		//Assert.assertNotEquals(123,345); //passed
		
		
		//Assert.assertTrue(true); //pass
		//Assert.assertTrue(false); //failed
//	Assert.fail();
		
		//Assert.assertTrue(1==2); //fail
		//Assert.assertTrue(1==1); //passed
		
		//Assert.assertFalse(1==2);  //passed
		//Assert.assertFalse(1==1);  //failed
		
		//Assert.fail();
		

		
	}
	
}
