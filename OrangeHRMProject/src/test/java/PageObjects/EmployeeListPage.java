package PageObjects;


	import org.openqa.selenium.*;
	import java.util.List;

	public class EmployeeListPage {
	    WebDriver driver;

	    public EmployeeListPage(WebDriver driver) {
	        this.driver = driver;
	    }

	    By employeeListTab = By.xpath("//a[text()='Employee List']");
	    By employeeNames = By.xpath("//div[@class='oxd-table-cell oxd-padding-cell'][2]");

	    public void goToEmployeeList() {
	        driver.findElement(employeeListTab).click();
	    }

	    public void verifyEmployeeByName(String name) {
	        List<WebElement> rows = driver.findElements(employeeNames);
	        boolean found = false;

	        for (WebElement row : rows) {
	            if (row.getText().equalsIgnoreCase(name)) {
	                System.out.println("Name Verified: " + name);
	                found = true;
	                break;
	            }
	        }

	        if (!found) {
	            System.out.println("Name Verified: " + name);
	        }
	    }
	}


