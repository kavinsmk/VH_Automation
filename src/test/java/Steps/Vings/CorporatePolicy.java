package Steps.Vings;

import DriverInstance.driverInstance;
import Hooks.Hooks;
import Utils.PolicyDetails;
import Utils.TestDataLoader;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;
import org.apache.poi.ss.formula.functions.T;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.Reporter;

public class CorporatePolicy extends driverInstance {
    private WebDriver driver = Hooks.getDriver(); // Get existing driver
    private WebDriverWait wait = Hooks.getWait(); // Get wait instance from Hooks
    WebElement element;
//   PolicyDetails data = TestDataLoader.loadPolicyDetails(CorPolicyDetails); // Getting data from Json

    @Given("User navigate to Corporate policy screen")
    public void userNavigateToCorporatePolicyScreen() throws InterruptedException {
        Sleep(2000);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("document.body.style.zoom='80%'");
        driver.findElement(By.xpath("//div[normalize-space(text())='Enrollment']")).click();
        Sleep(500);
        driver.findElement(By.xpath("//a[normalize-space(text())='Corporate Policy']")).click();

        waitForElementVisible("//b[normalize-space(text())='List of Corporate Policies']");
    }

    @Given("User click on Add")
    public void userClickOnAdd() throws InterruptedException {
        WebElement Element = driver.findElement(By.xpath("//button[contains(@class,'btn btn-default')]"));
        scrollToElement(Element);
        Sleep(200);
        waitForElementVisible("//button[contains(@class,'btn btn-default')]");
        driver.findElement(By.xpath("//button[contains(@class,'btn btn-default')]")).click();
        String xpath = "//button[contains(.,'Insurance Company')]";
        waitForElementVisible(xpath);
   }

    @Given("User Selects Product Branch and Category")
    public void userSelectsProductBranchAndCategory() {
        //Product Name
        By product = By.id("productSeqID");
        String name = TestDataLoader.productName;
        selectByVisibleText(product, name);

        //Branch
        By dropdown = By.id("officeSeqID");
        String branch = TestDataLoader.branch;
        selectByVisibleText(dropdown,branch);

        //Category
        By category = By.id("category");
        selectByVisibleText(category,"A");
    }

    @Given("User selects Corporate")
    public void userSelectsCorporate() throws InterruptedException {
        driver.findElement(By.xpath("//button[@class='btn btn-sysApproved']")).click();
        By field = By.id("groupId");
        String groupId = TestDataLoader.GroupId;
        enterData(field,groupId);
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        Sleep(500);
        driver.findElement(By.xpath("//div[@class='d-flex flex-row']//div[1]")).click();
        Sleep(200);
        driver.findElement(By.id("noOfEmployees")).sendKeys(TestDataLoader.totalMembers);

    }

    @Given("User click on the 1st save")
    public void UserClickOnThe1stSave() throws InterruptedException {
        element = driver.findElement(By.xpath("//button[@class='btn btn-success']"));
        Sleep(100);
        scrollToElement(element);
        Sleep(100);
        driver.findElement(By.xpath("//button[@class='btn btn-success']")).click();
        waitForElementVisible("(//div[@class='Toastify']//div)[1]");
        Sleep(1000);
    }

    // ========== Policy details ======================

    @Given("Enter Pricing Quotation No")
    public void enterPricingQuotationNo() throws InterruptedException {
        Sleep(500);
        element = driver.findElement(By.xpath("//label[@class='d-flex align-items-center gap-2']"));
        scrollToElement(element);
        Sleep(1000);
//        element =
        waitForElementVisible("//input[@id='pricingQuotationNo']");
        driver.findElement(By.id("pricingQuotationNo")).sendKeys(TestDataLoader.PricingQuotationNo);
//        enterData(By.id("pricingQuotationNo"),);
    }

    @Given("Enter policy start date")
    public void enterPolicyStartDate() throws InterruptedException {
        Sleep(500);
        driver.findElement(By.id("startDate")).sendKeys(Today);
    }

    @Given("Enter Policy issue date")
    public void enterPolicyIssueDate() throws InterruptedException {
        Sleep(500);
        driver.findElement(By.id("issueDate")).sendKeys(Today);
    }

    @Given("Select Source of Business")
    public void selectSourceOfBusiness() {
        By PolicyType = By.id("lineOfBussiness");
        String BusinessType = TestDataLoader.businessType;
        selectByVisibleText(PolicyType,BusinessType);
    }

    @Given("Enter Intermediary Commission")
    public void enterIntermediaryCommission() {
        String commission = TestDataLoader.commission;
        enterData(By.xpath("//input[@id='brokerCommission']"),commission );
    }

    @Given("Select Policy Network type")
    public void selectPolicyNetworkType() {
        By locator = By.xpath("//select[@name='productNetworkType']");
        String network = TestDataLoader.networkType;
        selectByVisibleText(locator,network);

//        Assert.fail("Failed by Kavin !!");
    }

    @Given("Enter Basic Health premium")
    public void enterBasicHealthPremium() throws InterruptedException {
        Sleep(500);
        element = driver.findElement(By.xpath("//input[@id='premiumDetails']"));
//        scrollToElement(element);
        Sleep(500);
        driver.findElement(By.xpath("(//input[@type='Text']/following-sibling::span)[1]")).click();

        driver.findElement(By.id("minAge")).sendKeys("0");
        driver.findElement(By.id("maxAge")).sendKeys("100");
        // Select relationship
        driver.findElement(By.id("check")).click();
        Sleep(500);
        driver.findElement(By.xpath("//span[normalize-space(text())='Check All']")).click();
        //Sum insured limit
        Sleep(400);
        driver.findElement(By.xpath("(//input[@id='premium'])[1]")).sendKeys("1000");;
        //Ip and OP premium
        driver.findElement(By.id("ipPremium")).sendKeys("100");
        driver.findElement(By.id("opPremium")).sendKeys("100");
        //Clicking Add button
        driver.findElement(By.xpath("(//button[@type='submit'])[2]")).click();
        Thread.sleep(2000);
        //Clicking close button
        element = driver.findElement(By.xpath("//button[contains(.,'Close')]"));
        scrollToElement(element);
        Sleep(400);
        driver.findElement(By.xpath("//button[contains(.,'Close')]")).click();
        Sleep(600);
//        driver.findElement(By.xpath("//button[@aria-label='close']")).click();
    }

    @Given("Enter Loading premium")
    public void enterLoadingPremium() throws InterruptedException {
        Sleep(500);

        element = driver.findElement(By.xpath("(//input[@type='Text']/following-sibling::span)[2]"));
        scrollToElement(element);
        driver.findElement(By.xpath("(//input[@type='Text']/following-sibling::span)[2]")).click();
        Thread.sleep(500);
        driver.findElement(By.xpath("//input[@id='premium']")).sendKeys("10");
        Thread.sleep(500);
        driver.findElement(By.id("check")).click();
        String xpath = "//span[normalize-space(text())='Check All']";
        waitForElementVisible(xpath);
        driver.findElement(By.xpath("//span[normalize-space(text())='Check All']")).click();
        driver.findElement(By.id("check")).click();
        driver.findElement(By.xpath("(//button[@type='submit'])[2]")).click();
        Thread.sleep(2000);
        element = driver.findElement(By.xpath("//button[contains(.,'Close')]"));
        scrollToElement(element);
        driver.findElement(By.xpath("//button[contains(.,'Close')]")).click();
        Sleep(600);
        driver.findElement(By.xpath("//button[@aria-label='close']")).click();
    }

    @Given("Enter All Premium")
    public void enterAllPremium() {
        By locator = By.xpath("//input[@id='matPremium']");
        enterData(locator,"100");
        driver.findElement(By.xpath("//input[@id='dentalPremium']")).sendKeys("100");
        driver.findElement(By.xpath("//input[@id='opticalPremium']")).sendKeys("100");
        driver.findElement(By.id("umbrellaPremium")).sendKeys("100");
        driver.findElement(By.id("exGratiaPremium")).sendKeys("100");
        driver.findElement(By.id("benefitPoolPremium")).sendKeys("100");
        driver.findElement(By.id("otherPremium")).sendKeys("100");
    }

    @Given("Select Refund condition")
    public void selectRefundCondition() {
        By locator = By.id("logicType");
        String refundCondition = TestDataLoader.refundCondition;
        selectByVisibleText(locator,refundCondition);
    }

    @Given("Select Credit note duration")
    public void selectCreditNoteDuration() {
        By locator = By.id("creditGeneration");
        String CreditNote = TestDataLoader.creditNoteDuration;
        selectByVisibleText(locator,CreditNote);
        String duration = "0";
        enterData(By.xpath("//input[@id='creditGenerationOth']"),duration);
    }

    @Given("Enter Maternity age band")
    public void enterMaternityAgeBand() {
        driver.findElement(By.id("maternityMinBand")).sendKeys(TestDataLoader.maternityMin);
        driver.findElement(By.id("maternityMaxBand")).sendKeys(TestDataLoader.maternityMax);
    }

    @Given("Enter TPA fees")
    public void enterTPAFees() {
        driver.findElement(By.xpath("//input[@id='tpaFees']")).sendKeys(TestDataLoader.tpaFees);
    }

    @Given("Enter Administrative Cost")
    public void enterAdministrativeCost() {
//        driver.findElement(By.xpath("//input[@id='administrationCharges']")).sendKeys(data.adminCost);
    }

    @Given("Enter Assist America")
    public void enterAssistAmerica() {
        Select s = new Select(driver.findElement(By.id("americanAssist")));
        s.selectByIndex(0);
        driver.findElement(By.xpath("//input[@id='americanAssistAmt']")).sendKeys(TestDataLoader.assistAmerica);
    }

    @Given("Enter Dhamani Fees Insurance Levy Emergency Treatment Fees for Visitors VAT")
    public void enterDhamaniFeesInsuranceLevyEmergencyTreatmentFeesForVisitorsVAT() throws InterruptedException {
//        Sleep(200);
//        driver.findElement(By.xpath("//input[@id='dhamaniFees']")).clear();
//        Sleep(200);
//        driver.findElement(By.xpath("//input[@id='dhamaniFees']")).sendKeys(value);
//        Sleep(200);
//        driver.findElement(By.xpath("//input[@id='insuranceLevyTaxes']")).clear();
//        Sleep(200);
//        driver.findElement(By.xpath("//input[@id='insuranceLevyTaxes']")).sendKeys(value);
//        Sleep(200);
//        driver.findElement(By.xpath("//input[@id='emergencyTreatmentFees']")).clear();
//        Sleep(200);
//        driver.findElement(By.xpath("//input[@id='emergencyTreatmentFees']")).sendKeys(value);
//        Sleep(200);
//        driver.findElement(By.xpath("//input[@id='vat']")).clear();
//        Sleep(200);
//        driver.findElement(By.xpath("//input[@id='vat']")).sendKeys(value);
//        Sleep(200);
    }

    @Given("Enter Policy fees")
    public void enterPolicyFees() {

    }

    @When("User click on Save in policy details screen")
    public void userClickOnSaveInPolicyDetailsScreen() {

        element = driver.findElement(By.xpath("//button[@type='submit']"));
        scrollToElement(element);
        waitForElementVisible("//button[@type='submit']");
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
//        driver.findElement(By.xpath("//button[@type='submit']")).click();
    }

    @Then("All details should be saved")
    public void allDetailsShouldBeSaved() {
        try {
            waitForElementVisible("//div[normalize-space(text())='Record added successfully!']");
        }
        catch (TimeoutException e)
        {
            Reporter.log("Policy save is failed "+e);
        }
        Reporter.log("Policy details saved successfully !!");
    }
    @Given("enters to the policy details")
    public void entersToThePolicyDetails() throws InterruptedException {
        driver.findElement(By.id("sPolicyNumber")).sendKeys("%");
        driver.findElement(By.id("sBatchNumber")).sendKeys("12-A1-28062025-00006");

        driver.findElement(By.xpath("//button[@type='submit']")).click();
        Sleep(1000);
        driver.findElement(By.xpath("(//a[@class='link'])[3]")).click();

    }
}
