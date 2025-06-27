package Hooks;

import DriverInstance.driverInstance;
import cucumber.api.Scenario;
import cucumber.api.java.After;
import cucumber.api.java.Before;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

public class Hooks extends driverInstance {

        public static WebDriver driver;
        private static boolean isFirstScenario = true; // Track first scenario



    @Before
    public void createBrowser(Scenario scenario ) throws InterruptedException, IOException {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-save-password-bubble");
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        options.setExperimentalOption("prefs", prefs);

        if (driver == null)
        {
            driver = new ChromeDriver(options);
            wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        }

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        if(isFirstScenario)
        {
//            driver.get("http://152.67.182.12:8080/Vidaltech/login");
////		driver.get("http://tpa.almadinatakaful.com/Vidaltech");
////		driver.get("http://172.20.254.42:8080/Vidaltech/");
//            driver.manage().window().maximize();
//            driver.findElement(By.id("floatingInput")).sendKeys("dev");
//            driver.findElement(By.id("floatingPassword")).sendKeys("dev@123");
//
//
//            driver.findElement(By.xpath("//button[@type='submit']")).click();
//            Thread.sleep(500);


//            driver.get("http://152.67.182.12:9090/ttk/onlineaccess.jsp?loginType=HOS");
//
//            Thread.sleep(1000);
//            JavascriptExecutor js = (JavascriptExecutor) driver;
//            js.executeScript("document.body.style.zoom='80%'");
//
//            driver.findElement(By.name("hosEmpaneId")).sendKeys("QAT-DOH-HOS-0117");
//            driver.findElement(By.name("hosUserId")).sendKeys("AL M7969");
//            driver.findElement(By.id("LoginId32")).sendKeys("Vidal@123");
//            Thread.sleep(500);
//            WebElement button = driver.findElement(By.xpath("//button[@type='submit']"));
//            Thread.sleep(1000);
//            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);
//
//            JavascriptExecutor js1 = (JavascriptExecutor) driver;
//            js1.executeScript("document.body.style.zoom='80%'");


//            try {
//                driver.findElement(By.className("svg-bg")).isDisplayed();
//                System.out.println("logged in with 1st tryyyyyyyyyyyyy\n");
//
//
//            } catch (Exception e) {
//
//                System.out.println("User was logged in already");
//
//                driver.findElement(By.xpath("//button[normalize-space(text())='Logout']")).click();
//                driver.findElement(By.xpath("//button[@type='submit']")).click();
//            }
            isFirstScenario = false;
        }

    }
    public static WebDriver getDriver() {
        return driver;
    }
    public static WebDriverWait getWait() {
        return wait; // Provide WebDriverWait instance globally
    }

    @After
    public void afterScenario( Scenario scenario)
    {
        if(scenario.isFailed())
        {
            System.out.println("Test Failed! Capturing Screenshot...");
            captureScreenshot(scenario.getName());

        }
    }
    private void captureScreenshot(String scenarioName) {
        TakesScreenshot ts = (TakesScreenshot) driver;
        File srcFile = ts.getScreenshotAs(OutputType.FILE);

        // Format time for unique file names
        String time = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        String screenshotName = scenarioName.replaceAll(" ", "_") + "_" + time + ".png";
        String destination = "screenshots/" + screenshotName;

        try {
            FileUtils.copyFile(srcFile, new File(destination));
            System.out.println("Screenshot saved at: " + destination);
        } catch (Exception e) {
            System.out.println("Failed to save screenshot: " + e.getMessage());
        }
        //driver.quit();
    }



}

