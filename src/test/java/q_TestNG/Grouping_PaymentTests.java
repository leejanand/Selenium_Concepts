package q_TestNG;

import org.testng.annotations.Test;

public class Grouping_PaymentTests {

	@Test(priority=1,groups= {"sanity","regression","functional"})
	void paymentinRupees()
	{
		System.out.println("payment in rupees....");
	}
	
	
	@Test(priority=2,groups= {"sanity","regression","functional"})
	void paymentinDollars()
	{
		System.out.println("payment in dollars....");
	}
	
}
