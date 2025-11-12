package Nepal_TestCases;

import java.time.Duration;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Nepal_PageObjects.Nepal_TestRidePage;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import nepal_Base_Classes.Nepal_BaseClass;

public class Nepal_Testride_Test extends Nepal_BaseClass {
	
	Nepal_TestRidePage nepal_TestRidePage;


	@BeforeClass
	public void setup()
	{
		driver.get("https://www.ultraviolette.com/np/testride");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		nepal_TestRidePage=new Nepal_TestRidePage(driver); 
	} 

	@Test(description="",priority = 0)
	@Feature("")
	@Description("")
	public void Enter_Name() throws InterruptedException
	{
		waitForElementToBeClickable(nepal_TestRidePage.Enter_Name);
		nepal_TestRidePage.enter_Name("6576gfgfv");
		Thread.sleep(2000);
		nepal_TestRidePage.Enter_Name.clear();
		Thread.sleep(2000);
		nepal_TestRidePage.enter_Name("Testing");
	}

	@Test(description="",priority = 1)
	@Feature("")
	@Description("")
	public void Mobile_Number() throws InterruptedException
	{
		waitForElementToBeClickable(nepal_TestRidePage.Mobile_Number);
		nepal_TestRidePage.mobile_Number("657667687gfgfv");
		Thread.sleep(2000);
		nepal_TestRidePage.Mobile_Number.clear();
		Thread.sleep(2000);
		nepal_TestRidePage.mobile_Number("8152946391");
	}
	
	@Test(description="",priority = 2)
	@Feature("")
	@Description("")
	public void Enter_Email() throws InterruptedException
	{
		waitForElementToBeClickable(nepal_TestRidePage.Enter_Email);
		nepal_TestRidePage.enter_Email("gtfygujgj.com");
		Thread.sleep(2000);
		nepal_TestRidePage.Enter_Email.clear();
		Thread.sleep(2000);
		nepal_TestRidePage.enter_Email("tejashwini.c@gmail.com");
	}
	
	@Test(description="",priority = 3)
	@Feature("")
	@Description("")
	public void Enter_Pincode() throws InterruptedException
	{
		waitForElementToBeClickable(nepal_TestRidePage.Enter_Pincode);
		nepal_TestRidePage.enter_Pincode("65BHG");
		Thread.sleep(2000);
		nepal_TestRidePage.Enter_Pincode.clear();
		Thread.sleep(2000);
		nepal_TestRidePage.enter_Pincode("56565");
		Thread.sleep(2000);
	}

	@Test(description="",priority = 4)
	@Feature("")
	@Description("")
	public void Consent_Checkbox() throws InterruptedException
	{
		waitForElementToBeClickable(nepal_TestRidePage.Consent_Checkbox);
		nepal_TestRidePage.consent_Checkbox();
		Thread.sleep(2000);

	}

	@Test(description="",priority = 5)
	@Feature("")
	@Description("")
	public void Subscribe_Checkbox() throws InterruptedException
	{
		waitForElementToBeClickable(nepal_TestRidePage.Subscribe_Checkbox);
		nepal_TestRidePage.subscribe_Checkbox();
		Thread.sleep(2000);

	}

	@Test(description="",priority = 6)
	@Feature("")
	@Description("")
	public void Book_Button() throws InterruptedException
	{
		waitForElementToBeClickable(nepal_TestRidePage.Book_Button);
		nepal_TestRidePage.book_Button();
		Thread.sleep(2000);
	}

}
