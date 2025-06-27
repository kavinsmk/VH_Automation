package Steps.ProviderLogin;

import Hooks.Hooks;
import cucumber.api.java.en.Given;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class LoginPage {

       private WebDriver driver = Hooks.getDriver(); // Get existing driver
    private WebDriverWait wait = Hooks.getWait(); // Get wait instance from Hooks

    static {
        // Format today's date
        LocalDate today = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String Today = today.format(formatter);
    }

    @Given("User navigating to the URL")
    public void userNavigatingToTheURL() throws InterruptedException {
//        driver.get("http://152.67.182.12:9090/ttk/onlineaccess.jsp?loginType=HOS");
        driver.get("http://68.233.112.186:9090/ttk/onlineaccess.jsp?loginType=HOS");

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("document.body.style.zoom='80%'");
    }

    @Given("User enters the credentials")
    public void userEntersTheCredentials() {
//        Oman dev
//        driver.findElement(By.name("hosEmpaneId")).sendKeys("QAT-DOH-HOS-0117");
//        driver.findElement(By.name("hosUserId")).sendKeys("AL M7969");
//        driver.findElement(By.id("LoginId32")).sendKeys("Vidal@123");

        driver.findElement(By.name("hosEmpaneId")).sendKeys("QAT-DOH-HOS-0115");
        driver.findElement(By.name("hosUserId")).sendKeys("KAVI83986");
        driver.findElement(By.id("LoginId32")).sendKeys("Vidal@123");
    }

    @Given("User clicks on Submit button")
    public void userClicksOnSubmitButton() throws InterruptedException {

        WebElement button = driver.findElement(By.xpath("//button[@name='mybutton']"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);
        Thread.sleep(500);

    }
}
