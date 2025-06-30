package Steps.Vings;

import Hooks.Hooks;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Login
{
    private WebDriver driver = Hooks.getDriver(); // Get existing driver
    private WebDriverWait wait = Hooks.getWait(); // Get wait instance from Hooks

    static {
        // Format today's date
        LocalDate today = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("ddMMyyyy");
        String Today = today.format(formatter);
    }

    @Given("User lands on Login page")
    public void userLandsOnLoginPage() {
        driver.get("http://152.67.182.12:8080/Vidaltech/login");
//        driver.get("http://tpa.almadinatakaful.com:8080/Vidaltech");
        driver.manage().window().maximize();
    }

    @Given("User enter the credentials")
    public void userEnterTheCredentials() {
        driver.findElement(By.id("floatingInput")).sendKeys("dev");
        driver.findElement(By.id("floatingPassword")).sendKeys("dev@123");
    }

    @When("User clicks on Login button")
    public void userClicksOnLoginButton() {

        driver.findElement(By.tagName("button")).click();


        try {
            driver.findElement(By.xpath("//span[@class='nav-item logout-li']//div[1]"));
            wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//span[@class='nav-item logout-li']//div[1]")));
        } catch (Exception e) {
            driver.findElement(By.xpath("//button[normalize-space(text())='Logout']")).click();
            driver.findElement(By.xpath("//button[@type='submit']")).click();
        }


    }

    @Then("User lands on home page")
    public void userLandsOnHomePage() {
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//span[@class='nav-item logout-li']//div[1]")));
    }

}
