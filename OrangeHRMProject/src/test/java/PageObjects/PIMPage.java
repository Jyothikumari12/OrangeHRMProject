package PageObjects;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;

	public class PIMPage {
	    WebDriver driver;

	    public PIMPage(WebDriver driver) {
	        this.driver = driver;
	    }

	    By addEmployeeBtn = By.xpath("//a[text()='Add Employee']");
	    By firstName = By.name("firstName");
	    By lastName = By.name("lastName");
	    By saveBtn = By.xpath("//button[@type='submit']");

	    public void clickAddEmployee() {
	        driver.findElement(addEmployeeBtn).click();
	    }

	    public void addEmployee(String fName, String lName) {
	        driver.findElement(firstName).sendKeys(fName);
	        driver.findElement(lastName).sendKeys(lName);
	        driver.findElement(saveBtn).click();
	    }
	}


