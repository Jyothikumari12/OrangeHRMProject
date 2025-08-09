package Tests;


	import org.testng.annotations.*;

import PageObjects.DashboardPage;
import PageObjects.EmployeeListPage;
import PageObjects.LoginPage;
import PageObjects.PIMPage;
import Utility.BaseTest;

	public class OrangeHRMTest extends BaseTest {

	    LoginPage loginPage;
	    DashboardPage dashboardPage;
	    PIMPage pimPage;
	    EmployeeListPage empListPage;

	    String[][] employees = {
	        {"Alice", "Smith"},
	        {"Bob", "Johnson"},
	        {"Carol", "Davis"},
	        {"David", "Miller"}
	    };

	    @BeforeClass
	    public void startTest() {
	        setUp();
	        loginPage = new LoginPage(driver);
	        dashboardPage = new DashboardPage(driver);
	        pimPage = new PIMPage(driver);
	        empListPage = new EmployeeListPage(driver);
	    }

	    @Test
	    public void automateHRMWorkflow() throws InterruptedException {
	        // Login
	        loginPage.login("Admin", "admin123");

	        // Go to PIM
	        dashboardPage.goToPIM();

	        // Add Employees
	        for (String[] emp : employees) {
	            pimPage.clickAddEmployee();
	            pimPage.addEmployee(emp[0], emp[1]);
	            Thread.sleep(2000);  // wait for saving
	            dashboardPage.goToPIM(); // navigate back to PIM
	        }

	        // Verify Employees
	        empListPage.goToEmployeeList();
	        Thread.sleep(2000);

	        for (String[] emp : employees) {
	            empListPage.verifyEmployeeByName(emp[0] + " " + emp[1]);
	        }

	        // Logout
	        dashboardPage.logout();
	    }

	    @AfterClass
	    public void closeTest() {
	        tearDown();
	    }
	}


