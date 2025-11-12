package Nepal_TestCases;

import java.time.Duration;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import Nepal_PageObjects.Nepal_Aboutpage;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import nepal_Base_Classes.Nepal_BaseClass;

public class Nepal_AboutpageTest extends Nepal_BaseClass {
	
	Nepal_Aboutpage nepal_Aboutpage;

	@BeforeClass
	public void setup() 
	{
		driver.get("https://www.ultraviolette.com/np/about");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		nepal_Aboutpage= new Nepal_Aboutpage(driver);
	}
	
	@Test(description="The actual page title perfectly matches the expected page title.",priority=0)
	@Feature("PageTitle")
	@Description("The actual page title perfectly matches the expected page title.")
	public void PageTitle()
	{
		nepal_Aboutpage.pageTitle();
	}
	
	@Test(description="The actual page heading perfectly matches the expected page heading.",priority=1)
	@Feature("PageHeading")
	@Description("The actual page heading perfectly matches the expected page heading.")
	public void PageHeading() throws InterruptedException
	{
		nepal_Aboutpage. pageHeading();
		scrollToElement(nepal_Aboutpage.Footer_Logo);
		Thread.sleep(3000);
		scrollToElement(nepal_Aboutpage.Page_Heading);
		Thread.sleep(3000);
	}
}

