package Nepal_PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

import nepal_Base_Classes.Nepal_Basepage;

public class Nepal_Enquiry_Page extends Nepal_Basepage {
	
	public Nepal_Enquiry_Page(WebDriver driver)
	{
		super(driver);
	}

	//locators


	public	@FindBy(xpath="(//div[@id='react-select-3-placeholder'])[1]")
	WebElement Select_One;

	public	@FindBy(xpath="(//div[@id='react-select-3-option-0'])[1]")
	WebElement F77;

	public	@FindBy(xpath="//div[text()='SELECT YOUR QUERY']")
	WebElement Select_Your_Query;
	
	public	@FindBy(xpath="(//div[@id='react-select-4-option-1'])[1]")
	WebElement Financing;

	public	@FindBy(id="enteredFullName")
	WebElement Enter_Name;

	
//	public	@FindBy(xpath="//div[text()='STATE']")
//	WebElement State;
//	
//	public	@FindBy(xpath="//div[text()='Karnataka']")
//	WebElement Karnataka;

	public	@FindBy(xpath="(//input[@id='enteredPincode'])[1]")
	WebElement Enter_Postal_Code;
	
	public	@FindBy(id="phone-text")
	WebElement Enter_Phone_Number;

	public	@FindBy(id="enteredEmailId")
	WebElement Enter_Email_Id;
	
	public	@FindBy(xpath="(//input[contains(@type,'checkbox')])[1]")
	WebElement Consent_CheckBox;

	public	@FindBy(xpath="(//input[contains(@type,'checkbox')])[2]")
	WebElement Subscribe_CheckBox;

	public @FindBy(xpath="//div[text()='NEXT']")
	WebElement Next_Button;


	//Action methods
	

	public void select_One()//String Option
	{
//		Actions action = new Actions(driver);
//		//Select_One.click();
//		action.moveToElement(Select_One).click().build().perform();
//		action.moveToElement(Select_One).click().sendKeys(Option).build().perform();
//		//action.moveToElement(F77_Superstreet).click().build().perform();
//		//F77_Mach2.click(); 
		
		Actions action = new Actions(driver);
		action.moveToElement(Select_One).click().sendKeys("F77").build().perform();
		F77.click();
		
		
	}

	public void select_Your_Query()//String Option
	{
//		Actions action = new Actions(driver);
//		action.moveToElement(Select_Your_Query).click().build().perform();
//		action.moveToElement(Select_Your_Query).click().sendKeys(Option).build().perform();
//		action.moveToElement(Financing).click().build().perform();
		
		Actions action = new Actions(driver);
		action.moveToElement(Select_Your_Query).click().sendKeys("Financing").build().perform();
		Financing.click();
	}

	public void enter_Name(String name)
	{
		Enter_Name.sendKeys(name);
	}
	
	
//	public void state()
//	{
//		Actions action = new Actions(driver);
//		action.moveToElement(State).click().sendKeys("Karnataka").build().perform();
//		Karnataka.click(); 
//	}
	
	public void enter_Phone_Number(String phonenumber)
	{
		Enter_Phone_Number.sendKeys(phonenumber);
	}

	public void enter_Postal_Code(String postalcode)
	{
		Enter_Postal_Code.sendKeys(postalcode);
	}

	public void enter_Email_Id(String email)
	{
		Enter_Email_Id.sendKeys(email);
	}
	
	public void consent_CheckBox()
	{
		Consent_CheckBox.click();
	}
	
	public void subscribe_CheckBox()
	{
		Subscribe_CheckBox.click();
	}

	public void next_Button()
	{
		Next_Button.click();
	}	
}


