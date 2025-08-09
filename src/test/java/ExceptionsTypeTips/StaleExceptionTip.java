package ExceptionsTypeTips;

public class StaleExceptionTip {
	/*
//StaleElementReferenceException-re-locate the element dynamically 
 //instead of relying on the cached @FindBy field
	 
	@FindBy(id = "submitBtn")
	private WebElement submitButton;
	
	
//you're bypassing the PageFactory's cached reference and
 // pulling a fresh element from the DOM	
	
	try 
	{
	    submitButton.click();
	} 
	catch (StaleElementReferenceException e)
	 {
	    // Re-locate using driver.findElement
	     
	    WebElement freshSubmit = driver.findElement(By.id("submitBtn"));
	    freshSubmit.click();
	}
	
	
	
	//utils
	 
	 public WebElement refreshElement(By locator) 
	 {
         return new WebDriverWait(driver, Duration.ofSeconds(10))
                                   .until(ExpectedConditions
                                   .presenceOfElementLocated(locator));
             
  WebElement freshSubmit = refreshElement(By.id("submitBtn"));
  freshSubmit.click();

}
	 
	 
	 */
	
	
	
}
