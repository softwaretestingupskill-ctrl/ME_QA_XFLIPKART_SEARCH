package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.WebElement;
import java.util.Set;
import java.util.HashSet;
import org.openqa.selenium.StaleElementReferenceException;





import java.beans.Transient;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import org.openqa.selenium.JavascriptExecutor;


// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases {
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
        driver.get("https://www.flipkart.com/");
    }

    @AfterTest
    public void endTest() {
        driver.close();
        driver.quit();

    }

    @Test
    public void testCase01() throws InterruptedException{
        driver.get("https://www.flipkart.com/");

        Thread.sleep(5000);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
         WebElement search = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.name("q")));
        search.sendKeys("Washing Machine");
        //System.out.println(search.getAttribute("value"));
        search.submit();

        WebElement Popularity = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//div[text()='Popularity']")));
    Popularity.click();
    wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
            By.xpath("//div[@class='XQDdHH']")));
             List<WebElement> ratings = driver.findElements(By.xpath("//div[@class='XQDdHH']"));

    int count = 0;
    for (WebElement ratingElement : ratings) {
        try {
            double rating = Double.parseDouble(ratingElement.getText());
            System.out.println("Ratings avaialble for washing machine products" + rating);
            if (rating <= 4.0) {
                count++;
            }
        } catch (Exception e) {
        }
    }
        System.out.println("Count of items with rating <= 4 stars: " + count);
    //search.clear();
    }

    
    @Test
    public void testCase02() {
        //driver.get("https://www.flipkart.com/");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement search = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.name("q")));
        search.sendKeys("iPhone");
        //System.out.println(search.getAttribute("value"));
        search.submit();
        ////div[@class='KzDlHZ']
        // List<WebElement> titles = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@class='KzDlHZ']")));
        // for(WebElement title: titles){

        // System.out.println("Title of Iphone products are : " + title.getText());

        // }
        //div[@class='UkUFwK']
        // List<WebElement> titles = driver.findElements(By.xpath("//div[@class='KzDlHZ']"));
        // List<WebElement> discounts = driver.findElements(By.xpath("//div[@class='UkUFwK']/span"));
            wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@class='KzDlHZ']")));


    //int totalItems = Math.min(titles.size(), discounts.size());
        int totalItems = driver.findElements(By.xpath("//div[@class='KzDlHZ']")).size();


    System.out.println("iPhones with > 17% discount:");

    for (int i = 0; i < totalItems; i++) {
        String title =driver.findElements(By.xpath("//div[@class='KzDlHZ']")).get(i).getText();
        String discountText = driver.findElements(By.xpath("//div[@class='UkUFwK']/span")).get(i).getText();

    
            int discount = Integer.parseInt(discountText.replaceAll("[^0-9]", ""));
            if (discount > 17) {
                System.out.println(title + " — " + discount + "% off");
            }
    totalItems-=totalItems;
        }
    
    
    }
   // search.clear();
        
    
   @Test
public void testCase03() {
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    WebElement search = wait.until(
        ExpectedConditions.visibilityOfElementLocated(By.name("q")));
    search.sendKeys("Coffee Mug");
    search.submit();

    By ratingLocator = By.xpath("//div[contains(text(),'4★ & above')]");
    boolean clicked = false;
    for (int i = 0; i < 3; i++) { 
        try {
            WebElement ratingcheckbox = wait.until(
                ExpectedConditions.elementToBeClickable(ratingLocator));
            ratingcheckbox.click();
            clicked = true;
            break;
        } catch (StaleElementReferenceException e) {
            System.out.println("Retrying click on rating checkbox (attempt " + (i+1) + ")");
        }
    }
    if (!clicked) {
        throw new RuntimeException("Could not click on rating checkbox after retries");
    }

    System.out.println("Top 5 Coffee Mugs (4★ & above) by reviews:");

    List<WebElement> products = wait.until(
        ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//div[@class='DOjaWF gdgoEp']")));

    class ProductInfo {
        String title;
        String imgUrl;
        long reviews;
        ProductInfo(String t, String i, long r) {
            title = t; imgUrl = i; reviews = r;
        }
    }

    List<ProductInfo> productList = new ArrayList<>();

    for (WebElement product : products) {
        try {
            String reviewsText = product.findElement(By.xpath(".//span[@class='Wphh3N']")).getText();
            long reviews = Long.parseLong(reviewsText.replaceAll("[^0-9]", ""));
            String title = product.findElement(By.xpath(".//a[@class='wjcEIp']")).getText();
            String imgUrl = product.findElement(By.cssSelector("img.DByuf4")).getAttribute("src");

            productList.add(new ProductInfo(title, imgUrl, reviews));
        } catch (StaleElementReferenceException e) {
        }
    }

    // Sort by reviews
    productList.sort((a, b) -> Long.compare(b.reviews, a.reviews));

    // Print top 5
    for (int i = 0; i < Math.min(5, productList.size()); i++) {
        ProductInfo p = productList.get(i);
        System.out.println(p.title + " — Image: " + p.imgUrl + " — Reviews: " + p.reviews);
    }
}
}