package Nepal_TestCases;

import java.time.Duration;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Nepal_PageObjects.Nepal_DeliveryDetails_Page;
import Nepal_PageObjects.Nepal_Signin_Page;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import nepal_Base_Classes.Nepal_BaseClass;

public class Neapl_DeliveryDetailsPage_Test extends Nepal_BaseClass{
	
	Nepal_Signin_Page nepal_Signin_Page;
	Nepal_DeliveryDetails_Page nepal_DeliveryDetails_Page;

	@BeforeClass
	public void setup()
	{
		driver.get("https://www.ultraviolette.com/signin");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		nepal_Signin_Page=new Nepal_Signin_Page(driver); 
		nepal_DeliveryDetails_Page=new Nepal_DeliveryDetails_Page(driver); 
	}  

	@Test(description="The actual page title perfectly matches the expected page title.",priority = 0)
	@Feature("PageTitle")
	@Description("The actual page title perfectly matches the expected page title.")
	public void Enter_Email()
	{
		nepal_Signin_Page.enter_Email("renejef230@hiepth.com");
	}

	@Test(description="The actual page title perfectly matches the expected page title.",priority = 1)
	@Feature("PageTitle")
	@Description("The actual page title perfectly matches the expected page title.")
	public void I_Accept_Checkbox()
	{
		nepal_Signin_Page.i_Accept_Checkbox();
	}


	@Test(description="The actual page title perfectly matches the expected page title.",priority = 2)
	@Feature("PageTitle")
	@Description("The actual page title perfectly matches the expected page title.")
	public void Proceed_Button() throws InterruptedException
	{
		nepal_Signin_Page.proceed_Button();
		Thread.sleep(8000);	
		nepal_Signin_Page.proceed_Button();
		Thread.sleep(5000);	
	}

	@Test(description=".",priority = 3)
	@Feature("")
	@Description("")
	public void enter_Name() throws InterruptedException
	{
		waitForElementToBeClickable(nepal_DeliveryDetails_Page.Enter_Name);
		nepal_DeliveryDetails_Page.enter_Name("Testing");
		Thread.sleep(3000);
	}

	@Test(description=".",priority = 4)
	@Feature("")
	@Description("")
	public void enter_Postal_Code() throws InterruptedException
	{
		nepal_DeliveryDetails_Page.enter_Postal_Code("57656TT5");
		Thread.sleep(3000);
		nepal_DeliveryDetails_Page.Enter_Postal_Code.clear();
		Thread.sleep(3000);
		nepal_DeliveryDetails_Page.enter_Postal_Code("560071");
	}

	@Test(description=".",priority = 5)
	@Feature("")
	@Description("")
	public void enter_Phone_Number() throws InterruptedException
	{
		nepal_DeliveryDetails_Page.enter_Phone_Number("576565");
		Thread.sleep(3000);
		nepal_DeliveryDetails_Page.Enter_Phone_Number.clear();
		Thread.sleep(3000);
		nepal_DeliveryDetails_Page.enter_Phone_Number("8152946391");
	}

	@Test(description=".",priority = 6)
	@Feature("")
	@Description("")
	public void check_Box()
	{
		nepal_DeliveryDetails_Page.check_Box();
	}

	@Test(description=".",priority = 7)
	@Feature("")
	@Description("")
	public void proceed_Button()
	{
		nepal_DeliveryDetails_Page.proceed_Button();
	}

	@Test(description=".",priority = 8)
	@Feature("")
	@Description("")
	public void Configure_Your_Ride() throws InterruptedException 
	{
		waitForElementToBeVisible(nepal_DeliveryDetails_Page.Configure_Your_Ride);
		nepal_DeliveryDetails_Page.configure_Your_Ride();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}

	@Test(description=".",priority = 9)
	@Feature("")
	@Description("")
	public void Sign_Out() throws InterruptedException
	{
		nepal_DeliveryDetails_Page.sign_Out();
		Thread.sleep(3000);
	}

}
