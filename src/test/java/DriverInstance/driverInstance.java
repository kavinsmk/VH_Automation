package DriverInstance;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Properties;

import static Hooks.Hooks.driver;

public class driverInstance
{

    public static WebDriverWait wait;
    public static final String path = "C:\\Users\\200174\\IdeaProjects\\Automation\\Files\\Data.properties";
    public static final String CorPolicyDetails = "src/test/resources/CorporatePolicyDetails.json";
    public String originalWindow;
    public String MemberId;
    public static String Today;
    public String Date;
    public static String Env;

    public static String getEnv() {
        return Env;
    }

    public static void setEnv(String env) throws IOException {
        //Save the Environment into properties file
        Properties props = new Properties();
        File file = new File(path);
        Properties p1 = new Properties();
        if (file.exists()) {
            try (FileInputStream in = new FileInputStream(file)) {
                props.load(in);
            }
        }
        props.setProperty("Env", env);
        // Save the Env in file (preserving other properties)
        try (FileOutputStream out = new FileOutputStream(file)) {
            props.store(out,"");
        }
        //Save in variable
        Env = env;
    }


    {
        try{
            Properties p1 = new Properties();
            FileInputStream fin = new FileInputStream(path);
            p1.load(fin);
            MemberId = p1.getProperty("Env");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }



    {
        try {
            MemberId = EnrollmentId();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private String EnrollmentId() throws IOException {
        Properties p1 = new Properties();
        FileInputStream fin = new FileInputStream(path);
        p1.load(fin);
        MemberId = p1.getProperty("MemberId");
        return MemberId;
    }

    //Taking the System date
    static {

            // Format today's date
            LocalDate today = LocalDate.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            Today = today.format(formatter);

    }

    //Wait for the Element visibility
    public static void waitForElementVisible(String xpath) {
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath(xpath)));
    }

    //Custom wait
    public static void Sleep(int MilliSeconds) throws InterruptedException {
        Thread.sleep(MilliSeconds);
    }

    //Scroll to the element
    public static void scrollToElement(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
    }

    //Select dropdown by text
    public static void selectByVisibleText(By locator, String visibleText) {
        WebElement dropdown = driver.findElement(locator);
        Select select = new Select(dropdown);
        select.selectByVisibleText(visibleText);
    }

    //Enter data into input field
    public static void enterData(By locator, String text) {
        driver.findElement(locator).clear();  // Optional: Clears old value
        driver.findElement(locator).sendKeys(text);
    }

}
