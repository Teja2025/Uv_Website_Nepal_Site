package Nepal_TestCases;

import java.time.Duration;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import Nepal_PageObjects.Nepal_Enquiry_Page;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import nepal_Base_Classes.Nepal_BaseClass;

public class Nepal_Enquiry_Test extends Nepal_BaseClass{

	Nepal_Enquiry_Page nepal_Enquiry_Page;

	@BeforeClass
	public void setup()
	{
		driver.get("https://www.ultraviolette.com/np/enquiry");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		nepal_Enquiry_Page=new Nepal_Enquiry_Page(driver); 
	} 


	@Test(description="",priority = 0)
	@Feature("")
	@Description("")
	public void Select_One() throws InterruptedException
	{
		//waitForElementToBeClickable(germany_Enquirypage.Select_One);
		//nepal_Enquiry_Page.select_One("F77");
		waitForElementToBeClickable(nepal_Enquiry_Page.Select_One);
		nepal_Enquiry_Page.select_One();
		Thread.sleep(2000);
	}

	@Test(description="",priority = 1)
	@Feature("")
	@Description("")
	public void Select_Your_Query() throws InterruptedException
	{
//		waitForElementToBeClickable(nepal_Enquiry_Page.Select_Your_Query);
//		nepal_Enquiry_Page.select_Your_Query("Finanzierung");
//		Thread.sleep(4000);
		waitForElementToBeClickable(nepal_Enquiry_Page.Select_Your_Query);
		nepal_Enquiry_Page.select_Your_Query();
		Thread.sleep(2000);

	}
	
	@Test(description="",priority = 2)
	@Feature("")
	@Description("")
	public void enter_Name() throws InterruptedException
	{
		waitForElementToBeClickable(nepal_Enquiry_Page.Enter_Name);
		nepal_Enquiry_Page.enter_Name("Testing56576");
		Thread.sleep(3000);
		nepal_Enquiry_Page.Enter_Name.clear();
		Thread.sleep(3000);
		nepal_Enquiry_Page.enter_Name("Testing");
	}



	////	@Test(description="",priority = 4)
	////	@Feature("")
	////	@Description("")
	////	public void State() throws InterruptedException
	////	{
	////		waitForElementToBeClickable(germany_Enquirypage.State);
	////		germany_Enquirypage.state();
	////		Thread.sleep(3000);
	////
	////	}
	
	@Test(description="",priority = 3)
	@Feature("")
	@Description("")
	public void Enter_Postal_Code() throws InterruptedException
	{
		waitForElementToBeClickable(nepal_Enquiry_Page.Enter_Postal_Code);
		nepal_Enquiry_Page.enter_Postal_Code("5656t");
		Thread.sleep(3000);
		nepal_Enquiry_Page.Enter_Postal_Code.clear();
		Thread.sleep(3000);
		nepal_Enquiry_Page.enter_Postal_Code("56565");

	}

	@Test(description="",priority = 4)
	@Feature("")
	@Description("")
	public void Enter_Phone_Number() throws InterruptedException
	{
		waitForElementToBeClickable(nepal_Enquiry_Page.Enter_Phone_Number);
		nepal_Enquiry_Page.enter_Phone_Number("5656t56776");
		Thread.sleep(3000);
		nepal_Enquiry_Page.Enter_Phone_Number.clear();
		Thread.sleep(3000);
		nepal_Enquiry_Page.enter_Phone_Number("8152946392");

	}

	@Test(description="",priority = 5)
	@Feature("")
	@Description("")
	public void Enter_Email_Id() throws InterruptedException
	{
		waitForElementToBeClickable(nepal_Enquiry_Page.Enter_Email_Id);
		nepal_Enquiry_Page.enter_Email_Id("fdryfc.com");
		Thread.sleep(3000);
		nepal_Enquiry_Page.Enter_Email_Id.clear();
		Thread.sleep(3000);
		nepal_Enquiry_Page.enter_Email_Id("tejashwini.c@ultraviolette.com");

	}

	@Test(description="",priority = 6)
	@Feature("")
	@Description("")
	public void consent_CheckBox()throws InterruptedException
	{
		waitForElementToBeClickable(nepal_Enquiry_Page.Consent_CheckBox);
		nepal_Enquiry_Page.consent_CheckBox();

	}

	@Test(description="",priority = 7)
	@Feature("")
	@Description("")
	public void Subscribe_CheckBox() throws InterruptedException
	{
		waitForElementToBeClickable(nepal_Enquiry_Page.Subscribe_CheckBox);
		nepal_Enquiry_Page.subscribe_CheckBox();

	}

	@Test(description="",priority = 8)
	@Feature("")
	@Description("")
	public void next_Button() throws InterruptedException
	{
		waitForElementToBeClickable(nepal_Enquiry_Page.Next_Button);
		nepal_Enquiry_Page.next_Button();
		Thread.sleep(3000);
	}
}
