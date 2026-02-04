package testCase;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObject.AccountRegistrationPage;
import pageObject.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistration extends BaseClass{

	
	@Test(groups={"Regression","Master"})
	public void verify_account_registration()
	{
		logger.info(" **** Starting TC001_AccountRegistration test ******");
		try
		{
		HomePage hp=new HomePage(driver);
		
		hp.clickMyaccount();
		logger.info("Clicking myaccount link...");
		hp.clickRegister();
		logger.info("Clicking register link...");

		AccountRegistrationPage regpage=new AccountRegistrationPage(driver);
		logger.info("Entering registration details ...");

		regpage.stFirstname(randomString().toUpperCase());
		regpage.setLastname(randomString().toUpperCase());
		regpage.setEmail(randomString()+"@gmail.com");
		regpage.setTelephone(randomnumber());
		
		String password=randomalphanumeric();	//makes pwd and confirm pwd same.
		
		regpage.setPassword(password);
		regpage.setConfPassword(password);
		regpage.setNewsletter();
		regpage.setPrivacyPolicy();
		regpage.clickContinue();
		logger.info("Validating confirmation msg...");

		String confirmsg=regpage.getConfirmationMsg();
		if(confirmsg.equals("Your Account Has Been Created!"))
		{
			Assert.assertTrue(true);
		}
		else
		{
			logger.error("Test failed...");
			logger.debug("Debug logs");
			Assert.assertTrue(false);
		}
		//Assert.assertEquals(confirmsg, "Your Account Has Been Created!!!");
		}
		catch (Exception e)
		{
			Assert.fail();
			
		}
		
		logger.info(" ****** Ending TC001_AccountRegistration test ******");

		
	}
	
	
}
