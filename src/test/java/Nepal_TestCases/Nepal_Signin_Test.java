package Nepal_TestCases;

import java.time.Duration;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Nepal_PageObjects.Nepal_Signin_Page;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import nepal_Base_Classes.Nepal_BaseClass;

public class Nepal_Signin_Test extends Nepal_BaseClass {
	
	Nepal_Signin_Page nepal_Signin_Page;
	
	@BeforeClass
	public void setup()
	{
		driver.get("https://www.ultraviolette.com/np/signin");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		nepal_Signin_Page=new Nepal_Signin_Page(driver); 
	}  



	@Test(description="The actual page title perfectly matches the expected page title.",priority = 0)
	@Feature("PageTitle")
	@Description("The actual page title perfectly matches the expected page title.")
	public void PageTitle() throws InterruptedException
	{
		nepal_Signin_Page.pageTitle();
	}

	@Test(description="The actual page title perfectly matches the expected page title.",priority = 1)
	@Feature("PageTitle")
	@Description("The actual page title perfectly matches the expected page title.")
	public void Enter_Email()
	{
		nepal_Signin_Page.enter_Email("fehati3146@mv6a.com");
	}

	@Test(description="The actual page title perfectly matches the expected page title.",priority = 2)
	@Feature("PageTitle")
	@Description("The actual page title perfectly matches the expected page title.")
	public void I_Accept_Checkbox()
	{
		nepal_Signin_Page.i_Accept_Checkbox();
	}


	@Test(description="The actual page title perfectly matches the expected page title.",priority = 3)
	@Feature("PageTitle")
	@Description("The actual page title perfectly matches the expected page title.")
	public void Proceed_Button() throws InterruptedException
	{
		nepal_Signin_Page.proceed_Button();
		Thread.sleep(5000);	
		nepal_Signin_Page.proceed_Button();
	}

}
