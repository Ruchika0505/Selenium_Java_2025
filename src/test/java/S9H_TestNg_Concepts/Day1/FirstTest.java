package S9H_TestNg_Concepts.Day1;

import org.testng.annotations.*;

public class FirstTest {

		@Test(priority=3)
		void logout()
		{
			System.out.println("Logout from application.....");
		}
		
		
		@Test(priority=1)
		void login()
		{
			System.out.println("Login to application.....");
		}

		@Test(priority=2)
		void openapp()
		{
			System.out.println("opening application...");
		}
		
	}

	
