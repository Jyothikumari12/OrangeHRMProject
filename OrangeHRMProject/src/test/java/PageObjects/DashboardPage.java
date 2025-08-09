package PageObjects;

import org.openqa.selenium.WebDriver;


//public class DashboardPage {
//
//	WebDriver d;
//	public DashboardPage(WebDriver driver)
//	{
//		d= driver;
//		PageFactory.initElements(d, this);
//	}
//	
//	public String getPageTitle()
//	{
//		return(d.getTitle());
//	}
//}



import org.openqa.selenium.By;
import org.openqa.selenium.interactions.Actions;

public class DashboardPage {
    WebDriver driver;

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
    }

    By pimMenu = By.xpath("//span[text()='PIM']");
    By logoutMenu = By.xpath("//span[@class='oxd-userdropdown-tab']");
    By logoutBtn = By.xpath("//a[text()='Logout']");

    public void goToPIM() {
        Actions actions = new Actions(driver);
        actions.moveToElement(driver.findElement(pimMenu)).click().perform();
    }

    public void logout() {
        driver.findElement(logoutMenu).click();
        driver.findElement(logoutBtn).click();
    }
}
