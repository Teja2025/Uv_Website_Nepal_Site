package Nepal_TestCases;

import java.awt.AWTException;
import java.time.Duration;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import Nepal_PageObjects.Nepal_Contact_Page;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import nepal_Base_Classes.Nepal_BaseClass;

public class Nepal_Contact_Test extends Nepal_BaseClass{
	
	Nepal_Contact_Page nepal_Contact_Page;// Declare contactPage at the class level to reuse in each test method
	    
	    @BeforeClass
	    public void setup() throws InterruptedException {
	        driver.get("https://www.ultraviolette.com/np/contact");
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	        nepal_Contact_Page = new Nepal_Contact_Page(driver);  
	      
	    }
	    
	    
	    @Test(description="The actual page title perfectly matches the expected page title.",priority = 0)
	    @Feature("PageTitle")
	    @Description("The actual page title perfectly matches the expected page title.")
	    public void PageTitle()
	    {
	    	nepal_Contact_Page.pageTitle();
	    }
	    
	    @Test(description="The actual page heading perfectly matches the expected page heading.",priority = 1)
	    @Feature("PageHeading")
	    @Description("The actual page heading perfectly matches the expected page heading.")
	    public void PageHeading()
	    {
	    	nepal_Contact_Page.pageHeading();
	    }

	    @Test(description="The 'General Query' email link is clickable and successfully navigates to the corresponding General Query email page.",priority = 2)
	    @Feature("General Query email link")
	    @Description("The 'General Query' email link is clickable and successfully navigates to the corresponding General Query email page.")
	    public void GeneralQuery() throws InterruptedException, AWTException {
	    	nepal_Contact_Page.generalQuery();  
	        Thread.sleep(2000); 
	      //  robot();
	    }

	    @Test(description="The 'General Query' email link is clickable and successfully navigates to the corresponding General Query email page.",priority = 3)
	    @Feature("Grievances email link")
	    @Description("The 'General Query' email link is clickable and successfully navigates to the corresponding General Query email page.")
	    public void Grievances() throws InterruptedException, AWTException {
	    	nepal_Contact_Page.grievances();  
	        Thread.sleep(2000); 
	      //  robot();
	    }
	    
	    @Test(description="The 'General Query' email link is clickable and successfully navigates to the corresponding General Query email page.",priority = 4)
	    @Feature("Careers email link")
	    @Description("The 'General Query' email link is clickable and successfully navigates to the corresponding General Query email page.")
	    public void Careers() throws InterruptedException, AWTException {
	    	nepal_Contact_Page.careers();  
	        Thread.sleep(2000); 
	       // robot();
	    }
	    
	    @Test(description="The UV Headquarters address perfectly matches the actual address.",priority = 5)
	    @Feature("UV Headquarters address")
	    @Description("The UV Headquarters address perfectly matches the actual address.")
	    public void uvHeadquarters()throws InterruptedException{
	    	nepal_Contact_Page.uvHeadquarters();  
	        Thread.sleep(2000); 
	    }
	    
	    @Test(description="The UV Hanger Direction image is clickable and successfully navigates to the corresponding UV Hanger map.",priority = 6)
	    @Feature("UV Hanger Direction image")
	    @Description("The UV Hanger Direction image is clickable and successfully navigates to the corresponding UV Hanger map.")
	    public void UvHangerDirection() throws InterruptedException{
	       parentToSwitch(nepal_Contact_Page.uv_hanger);
	        Thread.sleep(2000); 
	    } 

}
