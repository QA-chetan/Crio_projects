package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.logging.Level;
// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;
import net.bytebuddy.asm.Advice.Enter;

public class TestCases {

    ChromeDriver driver;

    /*
     * TODO: Write your tests here with testng @Test annotation. 
     * Follow `testCase01` `testCase02`... format or what is provided in instructions
     */
 /*
     * Do not change the provided methods unless necessary, they will help in automation and assessment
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
        //Navigate to this google form.
        driver.get("https://docs.google.com/forms/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/viewform");

        //Fill in Crio Learner in the 1st text box
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement nameElement = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[@role='heading'][.//span[normalize-space()='Name']]/following::input[@type='text'][1]")));
        nameElement.sendKeys("Crio Learner");
        System.out.println(nameElement.getText());
        // Thread.sleep(2000);

        long epoch = System.currentTimeMillis() / 1000;

        //Write down "I want to be the best QA Engineer! 1710572021'' where 1710572021 is variable - needs to be the current epoch time.
        WebElement answerElement = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[@role='heading'][.//span[normalize-space()='Why are you practicing Automation?']]/following::textarea[1]")));
        answerElement.sendKeys("I want to be the best QA Engineer!" + " " + epoch);
        System.out.println(answerElement.getText());
        // Thread.sleep(2000);


        //Enter your Automation Testing experience in the next radio button
        WebElement experienceElement = driver.findElement(By.id("i16"));
        experienceElement.click();
        // Thread.sleep(3000);


        //Select Java, Selenium and TestNG from the next check-box
        List<WebElement> learningElements = driver.findElements(By.xpath("//*[contains(@class, 'Yri8Nb')]"));
        for (WebElement element : learningElements) {
            if (element.getText().equals("Java") || element.getText().equals("Selenium") || element.getText().equals("TestNG")) {
                element.click();
            }
        }


        //Provide how you would like to be addressed in the next dropdown
        WebElement callingElement = wait.until(ExpectedConditions.elementToBeClickable(
                By.className("ry3kXd")));
        callingElement.click();
        WebElement selectCallingElement = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[@role='option' and @data-value='Mr']")));
        selectCallingElement.click();
        // Thread.sleep(1000);

        
        //Provided the current date minus 7 days in the next date field, it should be dynamically calculated and not hardcoded.
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        String date = LocalDate.now().minusDays(7).format(formatter);
        System.out.println("date = " + date);
        WebElement dateElement = driver.findElement(By.xpath(
                "//div[@role='heading'][.//span[normalize-space()='What was the date 7 days ago?']]"
                + "/following::input[@type='date'][1]"));
        dateElement.sendKeys(date);
        // Thread.sleep(3000);

        //Provide the time 07:30 in the next field (Can also be in 24 hour clock)
        WebElement hourElement = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("input[aria-label='Hour']")));
        WebElement minuteElement = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("input[aria-label='Minute']")));

        hourElement.sendKeys("07");
        minuteElement.sendKeys("30");
        // Thread.sleep(3000);

        //submission
        WebElement submitButton = driver.findElement(By.xpath(
                "//div[@role='button' and normalize-space(.)='Submit']"));
        submitButton.click();
        // Thread.sleep(3000);

        //You will see a success message on the website. Print the same message on the console upon successful completion
        WebElement successMessageElement = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[normalize-space(.)='Thanks for your response, Automation Wizard!']")));
        if (successMessageElement.getText().equalsIgnoreCase("Thanks for your response, Automation Wizard!")) {
            System.out.println("Form submitted successfully: " + successMessageElement.getText());
        }
    }

    @AfterTest
    public void endTest() {
        driver.close();
        driver.quit();

    }
}
