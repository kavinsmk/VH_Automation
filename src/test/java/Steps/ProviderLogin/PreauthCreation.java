package Steps.ProviderLogin;

import DriverInstance.driverInstance;
import Hooks.Hooks;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.Reporter;

import java.io.*;
import java.util.Iterator;
import java.util.Properties;
import java.util.Set;


public class PreauthCreation extends driverInstance {
    private WebDriver driver = Hooks.getDriver(); // Get existing driver
    private WebDriverWait wait = Hooks.getWait(); // Get wait instance from Hooks


    @Given("User is on Provider login screen")
    public void userIsOnProviderLoginScreen() throws InterruptedException {
//        System.out.println("Orgin : " + driver.getWindowHandles().size());
//        System.out.println("Before Titile : " + driver.getTitle());

        String parentWindowhandler = driver.getWindowHandle();
        String subWindowHandler = null;

        Set<String> handles = driver.getWindowHandles();
        Iterator<String> iterator = handles.iterator();
        while (iterator.hasNext()) {
            subWindowHandler = iterator.next();
        }

        driver.switchTo().window(subWindowHandler);
        Thread.sleep(500);
        driver.manage().window().maximize();
//        System.out.println("After Titile : " + driver.getTitle());
        JavascriptExecutor js1 = (JavascriptExecutor) driver;
        js1.executeScript("document.body.style.zoom='80%'");


        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//h4[normalize-space(text())='Provider Dashboard']")));
    }

    @Given("User clicks on Proceed")
    public void userClicksOnProceed() throws InterruptedException {
        Thread.sleep(2000);
        driver.findElement(By.xpath("//button[@type='button']")).click();
    }

    @Given("User lands on CHeck Eligibility screen")
    public void userLandsOnCHeckEligibilityScreen() {
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//h4[normalize-space(text())='Check Eligibility']")));
    }

    @Given("User enters the Member id")
    public void userEntersTheMemberId() throws IOException, InterruptedException {
        driver.findElement(By.id("enrollId")).sendKeys(MemberId);
        Thread.sleep(500);
    }

    @When("User Clicks on Check Eligibility button")
    public void userClicksOnCheckEligibilityButton() {
        driver.findElement(By.tagName("button")).click();
    }

    @Then("User selects the member from the list")
    public void userSelectsTheMemberFromTheList() throws IOException, InterruptedException {
        Thread.sleep(1000);
        String text = "//td[normalize-space(text())=" + MemberId + "]";
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", driver.findElement(By.xpath(text)));
        Thread.sleep(500);
        driver.findElement(By.xpath("//input[@value=" + MemberId + "]")).click();
        Thread.sleep(500);
    }

    @When("User clicks the Check Eligibility")
    public void userClicksTheCheckEligibility() throws InterruptedException {

        WebElement element = driver.findElement(By.tagName("button"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
        Thread.sleep(500);
        element.click();
    }

    @Then("User lands on ELIGIBILITY CHECK screen")
    public void userLandsOnELIGIBILITYCHECKScreen() {
        driver.findElement(By.xpath("//h4[normalize-space(text())='ELIGIBILITY CHECK']")).getText();
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//h4[normalize-space(text())='ELIGIBILITY CHECK']")));
    }

    @Then("User checks the Eligibility result")
    public void userChecksTheEligibilityResult() throws InterruptedException {
        String result = driver.findElement(By.xpath("(//div[@id='contentArea']//strong)[1]")).getText();
//        System.out.println(result);
        switch (result) {
            case "YES": {
                break;
            }
            case "NO": {
                throw new RuntimeException("Check eligibility is failed for this Member id (" + MemberId + ")");
            }
        }
        if(result.equals("NO"))
            Assert.fail();
    }

    @Then("User clicks on proceed button")
    public void userClicksOnProceedButton() throws InterruptedException {
        WebElement element = driver.findElement(By.xpath("//button[contains(.,'Proceed')]"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
        Thread.sleep(500);
        element.click();
    }

    @Given("User lands on Online Pre-Approval screen")
    public void userLandsOnOnlinePreApprovalScreen() {
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//h4[normalize-space(text())='Online Pre-Approval']")));
    }

    @Given("Enter Admission date")
    public void enterAdmissionDate() {
        driver.findElement(By.name("treatmentDate")).sendKeys(Today);
    }

    @Given("Select doctor")
    public void selectDoctor() throws InterruptedException {
//        driver.findElement(By.id("clinicianName")).sendKeys("ALMAHAMAD");
        driver.findElement(By.id("clinicianName")).sendKeys("shilpa");

        Thread.sleep(500);
        driver.findElement(By.xpath("//div[@class='sdmTextDiv']//div[1]")).click();
        }

    @Given("Enter Complaints and Duration")
    public void enterComplaintsAndDuration() {
        //commit
        driver.findElement(By.name("presentingComplaints")).sendKeys("Fever");
        driver.findElement(By.name("ailmentDurationText")).sendKeys("0");
    }

    @Given("Click on Add for ICD")
    public void clickOnAddForICD() throws InterruptedException {
        WebElement element = driver.findElement(By.xpath("(//button[@name='Button'])[1]"));
        driver.findElement(By.xpath("(//button[@name='Button'])[1]")).click();
        Thread.sleep(2000);
//        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//td[normalize-space(text())='Principal']")));
        }

    @Given("Enter Diagnosis Code and Duration")
    public void enterDiagnosisCodeAndDuration() throws InterruptedException {
        driver.findElement(By.id("icdCode")).sendKeys("R50.9");
        Thread.sleep(500);
        driver.findElement(By.xpath("//div[@class='sdmTextDiv']//div[1]")).click();
        driver.findElement(By.id("durationOfAilment")).sendKeys("0");

    }

    @Given("Enter Activity Code and Quantity")
    public void enterActivityCodeAndQuantity() throws InterruptedException {
        driver.findElement(By.id("internalCode")).sendKeys("CON0029");
        Thread.sleep(500);
        driver.findElement(By.xpath("//div[@class='sdmTextDiv']//div[1]")).click();
        driver.findElement(By.id("activityQuantity")).sendKeys("1");
    }

    @Given("Click on Add for Activity")
    public void clickOnAddForActivity() throws InterruptedException {
        WebElement element = driver.findElement(By.xpath("(//button[@name='Button'])[2]"));
        element.click();
        Thread.sleep(2000);
//        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//th[normalize-space(text())='Gross Price']")));

    }

    @When("User click on Submit")
    public void userClickOnSubmit() {
        WebElement element = driver.findElement(By.xpath("//button[@accesskey='s']"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
        driver.findElement(By.xpath("//button[@accesskey='s']")).click();

    }

    @Then("Preauth should be created")
    public void preauthShouldBeCreated() throws InterruptedException, IOException {
         wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//strong[contains(text(),'')]")));
        String preApprovalNo = driver.findElement(By.xpath("(//td[@class='formLabel']/strong)[2]"))
                .getText()
                .replaceAll("[^0-9]", "");  // Keeps only digits
        Reporter.log("Your Pre-Approval No: " + preApprovalNo,true);

        Properties props = new Properties();
        File file = new File(path);


        if (file.exists()) {
            try (FileInputStream in = new FileInputStream(file)) {
                props.load(in);
            }
        }
        props.setProperty("PreApprovalNo", preApprovalNo);
        // Save back to the same file (preserving other properties)
        try (FileOutputStream out = new FileOutputStream(file)) {
            props.store(out, "Updated Preauth no in file");
        }
    }

}
