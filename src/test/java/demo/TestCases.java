package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;
import java.util.logging.Level;
// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases extends Wrappers {
    ChromeDriver driver;

    /*
     * TODO: Write your tests here with testng @Test annotation.
     * Follow `testCase01` `testCase02`... format or what is provided in
     * instructions
     */

    /*
     * Do not change the provided methods unless necessary, they will help in
     * automation and assessment
     */
    @BeforeTest
    public void startBrowser() {
        System.setProperty("java.util.logging.config.file", "logging.properties");

        // NOT NEEDED FOR SELENIUM MANAGER
        // WebDriverManager.chromedriver().timeout(30).setup();

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log");

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
    }

    @Test
    public void testCase01() throws InterruptedException {
        driver.get(
                "https://docs.google.com/forms/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/viewform?pli=1");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        WebElement FirstInput = wait
                .until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@aria-labelledby='i1 i4']")));
        // WebElement FirstInput =
        // driver.findElement(By.xpath("//input[@aria-labelledby='i1 i4']"));
        clickAction(FirstInput);
        sendkeys(FirstInput, "Crio Learner");

        long epochMillis = System.currentTimeMillis() / 1000;
        driver.findElement(By.xpath("//textarea[@jscontroller='gZjhIf']"))
                .sendKeys("I want to be the best QA Engineer!" + epochMillis);
        // selecting experience radio button 0f 0-2 years
        // driver.findElement(By.id("i16")).click();

        List<WebElement> options = driver.findElements(By.xpath("//label[.//span[contains(@class,'OIC90c')]]"));

        for (WebElement option : options) {
            String text = option.getText().replace(" ", "").trim();
            if (text.equals("3-5")) {
                option.click();
                break;
            }
        } 

        // Selecting skills checkboxes
        List<WebElement> parentele = driver.findElements(By.className("eBFwI"));
        for (WebElement webElement : parentele) {
            String optionText = webElement.findElement(By.tagName("span")).getText();
            if (optionText.contains("Selenium") || optionText.contains("Java") || optionText.contains("TestNG")) {
                WebElement skills = webElement
                        .findElement(By.xpath(".//div[@class='uVccjd aiSeRd FXLARc wGQFbe BJHAP oLlshd']"));
                clickAction(skills);
            }
        }

        // selecting checkboxes
        driver.findElement(By.xpath("//div[@role='listbox']")).click();
        WebElement calldropdown = wait
                .until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@role='option' and @data-value='Mr']")));
        clickAction(calldropdown);
        Thread.sleep(2000);

        // selecting date
        WebElement dateElement = driver.findElement(By.xpath("//input[@aria-labelledby='i56']"));
        String date = localdate();
        sendkeys(dateElement, date);

        // Selecting time
        driver.findElement(By.xpath("//input[@aria-label='Hour']")).sendKeys("07");
        driver.findElement(By.xpath("//input[@aria-label='Minute']")).sendKeys("30");
      //hello
        // selection format dropdown on time
        // driver.findElement(By.xpath("//div[contains(@class,'KKjvXb') and
        // @data-value='AM']")).click();
        // WebElement formatoption =
        // wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@role='option'
        // and @data-value='PM']")));
        // clickAction(formatoption);

        // clicking on submit button
        WebElement submit = driver.findElement(By.xpath("//span[text()='Submit']"));
        clickAction(submit);

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        String Endtext = driver.findElement(By.xpath("//div[text()='Thanks for your response, Automation Wizard!']"))
                .getText();
        System.out.println(Endtext);
    } 

    @AfterTest
    public void endTest() {
        driver.close();
        driver.quit();

    }
}