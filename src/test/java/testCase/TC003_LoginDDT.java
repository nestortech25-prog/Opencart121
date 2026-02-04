package testCase;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObject.HomePage;
import pageObject.LoginPage;
import pageObject.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;

/*
  Data is valid - login success - test passed - logout
  Data is valid - login failed - test failed
  
  Data is invalid - login successful - test failed - logout
  Data is invalid - login failed - test passed
 */

public class TC003_LoginDDT extends BaseClass{
	
	@Test(dataProvider="LoginData", dataProviderClass=DataProviders.class,groups="Datadriven")
	public void verify_loginDDT(String email, String pwd, String exp)
	{
		logger.info("****** Starting TC003_LoginDDT ******");
		
		try
		{
		//HomePage
		HomePage hp=new HomePage(driver);
		hp.clickMyaccount();
		hp.clickLogin();
		
		//LoginPage
		LoginPage lp=new LoginPage(driver);
		lp.setemail(email);
		lp.setpassword(pwd);
		lp.clicklogin();
		
		//MyAccountPage
		MyAccountPage mcc=new MyAccountPage(driver);
		boolean targetpage=mcc.isMyAcountPageExist();
		
		if(exp.equalsIgnoreCase("Valid"))
		{
			if(targetpage==true)
			{
				mcc.clickLogout();
				Assert.assertTrue(true);
			}
			else
			{
				Assert.assertTrue(false);
			}
		}
		
		if(exp.equalsIgnoreCase("Invalid"))
		{
			if(targetpage==true)
			{
				mcc.clickLogout();
				Assert.assertTrue(false);
			}
			else
			{
				Assert.assertTrue(true);
			}
		}
		
		}catch (Exception e)
		{
			Assert.fail();
		}
		
		logger.info("****** Finished TC003_LoginDDT ******");
		
		
		
	}

}
