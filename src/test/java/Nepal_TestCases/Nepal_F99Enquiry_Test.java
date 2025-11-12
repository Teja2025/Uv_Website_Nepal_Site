package Nepal_TestCases;

import java.time.Duration;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Nepal_PageObjects.Nepal_F99Enquiry_Page;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import nepal_Base_Classes.Nepal_BaseClass;

public class Nepal_F99Enquiry_Test extends Nepal_BaseClass{
	
	Nepal_F99Enquiry_Page nepal_F99Enquiry_Page;

	@BeforeClass
	public void setup()
	{
		driver.get("https://www.ultraviolette.com/np/f99/enquiry");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		nepal_F99Enquiry_Page=new Nepal_F99Enquiry_Page(driver); 
	} 


	@Test(description="",priority = 0)
	@Feature("")
	@Description("")
	public void Full_Name() throws InterruptedException
	{
		waitForElementToBeClickable(nepal_F99Enquiry_Page.Full_Name);
		nepal_F99Enquiry_Page.full_Name("T654756");
		Thread.sleep(3000);
		nepal_F99Enquiry_Page.Full_Name.clear();
		Thread.sleep(3000);
		nepal_F99Enquiry_Page.full_Name("Testing");
	}
	
	@Test(description="",priority = 1)
	@Feature("")
	@Description("")
	public void Pincode() throws InterruptedException
	{
		waitForElementToBeClickable(nepal_F99Enquiry_Page.Pincode);
		nepal_F99Enquiry_Page.pincode("hfuy65677");
		nepal_F99Enquiry_Page.Pincode.clear();
		Thread.sleep(3000);
		nepal_F99Enquiry_Page.pincode("56567");
		Thread.sleep(3000);
	}

	@Test(description="",priority = 2)
	@Feature("")
	@Description("")
	public void mobile_Number() throws InterruptedException
	{
		waitForElementToBeClickable(nepal_F99Enquiry_Page.Mobile_Number);
		nepal_F99Enquiry_Page.mobile_Number("666666666666666666");
		Thread.sleep(3000);
		nepal_F99Enquiry_Page.Mobile_Number.clear();
		Thread.sleep(3000);
		nepal_F99Enquiry_Page.mobile_Number("8152946391");
		Thread.sleep(3000);
	}
	
	@Test(description="",priority = 3)
	@Feature("")
	@Description("")
	public void Email() throws InterruptedException
	{
		waitForElementToBeClickable(nepal_F99Enquiry_Page.Email);
		nepal_F99Enquiry_Page.email("fctrfv.com");
		nepal_F99Enquiry_Page.Email.clear();
		Thread.sleep(3000);
		nepal_F99Enquiry_Page.email("tejashwini.c@ultraviolette.com");
		Thread.sleep(3000);
	}
	
	@Test(description="",priority = 4)
	@Feature("")
	@Description("")
	public void Consent_Checkbox() throws InterruptedException
	{
		waitForElementToBeClickable(nepal_F99Enquiry_Page.Next);
		nepal_F99Enquiry_Page.consent_Checkbox();
	}
	
	@Test(description="",priority = 5)
	@Feature("")
	@Description("")
	public void Subscribe_Checkbox() throws InterruptedException
	{
		waitForElementToBeClickable(nepal_F99Enquiry_Page.Next);
		nepal_F99Enquiry_Page.subscribe_Checkbox();
	}
	

	@Test(description="",priority = 6)
	@Feature("")
	@Description("")
	public void next() throws InterruptedException
	{
		waitForElementToBeClickable(nepal_F99Enquiry_Page.Next);
		nepal_F99Enquiry_Page.next();
	}

}
