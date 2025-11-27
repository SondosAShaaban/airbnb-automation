package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.time.LocalDate;

public class HomePage {
    private WebDriver driver;
    private WebDriverWait wait;
public HomePage(WebDriver driver){
    this.driver = driver;
    this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
}

    private By onePriceGotItButton = By.xpath("//button[normalize-space()='Got it']");
    private By whereButton = By.id("bigsearch-query-location-input");
    private By whenButton = By.xpath("//div[@role='button' and .//div[contains(.,'When')]]");
    private By whoButton = By.xpath("//div[@role='button' and .//div[contains(.,'Who')]]");
    private By searchButton = By.cssSelector("button[data-testid=\"structured-search-input-search-button\"]");
    private By dateButton (LocalDate date){
        String dateString = date.toString();
        return By.cssSelector("button[data-state--date-string=\"" + dateString + "\"]");
    }
    //private By calendarDays = By.cssSelector("button[data-state--date-string]");

    private By addAdult = By.cssSelector("button[data-testid=\"stepper-adults-increase-button\"]");
    private By addChildren = By.cssSelector("button[data-testid=\"stepper-children-increase-button\"]");

    public void waitForPageToLoad() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(whereButton));
    }

    public void dismissOnePriceModalIfPresent() {
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(3));

            WebElement gotIt = shortWait.until(
                    ExpectedConditions.elementToBeClickable(onePriceGotItButton)
            );
            gotIt.click();

            // wait until the popup disappears so it doesn't block element interaction
            shortWait.until(ExpectedConditions.invisibilityOfElementLocated(onePriceGotItButton));

        } catch (TimeoutException e) {
            // popup didn't show up this time –> ignore
        } catch (NoSuchElementException | StaleElementReferenceException e) {

        }
    }

    //Search for location
    public void setLocation(String location){
        //WebElement input = wait.until(ExpectedConditions.elementToBeClickable(whereButton));
        //driver.findElement(whereButton).click();
        WebElement where = wait.until(ExpectedConditions.elementToBeClickable(whereButton));
        where.click();
        driver.findElement(whereButton).sendKeys(location);
        driver.findElement(whereButton).sendKeys(Keys.ENTER);
    }

    //Select checkIn and checkOut dates
    public void setDuration(LocalDate checkIn, LocalDate checkOut){

        WebElement when = wait.until(ExpectedConditions.elementToBeClickable(whenButton));
        when.click();

        // if for any reason the calendar didn’t stay open, click again
        WebElement checkInDate;
        try {
             checkInDate = wait.until(
                    ExpectedConditions.elementToBeClickable(dateButton(checkIn))
            );
            checkInDate.click();
        } catch (TimeoutException e) {
            // calendar probably closed, click again
            when = wait.until(ExpectedConditions.elementToBeClickable(whenButton));
            when.click();

             checkInDate = wait.until(
                    ExpectedConditions.elementToBeClickable(dateButton(checkIn))
            );
//            checkInDate.click();
        }
        //WebElement checkInDate = wait.until(ExpectedConditions.elementToBeClickable(dateButton(checkIn)));
        checkInDate.click();

        WebElement checkOutDate = wait.until(ExpectedConditions.elementToBeClickable(dateButton(checkOut)));
        checkOutDate.click();

//        WebElement when = wait.until(ExpectedConditions.elementToBeClickable(whenButton));
//        when.click();
//        when.click();

        //driver.findElement(whenButton).click();


//        driver.findElement(dateButton(checkOut)).click();

//        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(whenButton));
//        driver.findElement(whenButton).click();
//        input  = wait.until(ExpectedConditions.elementToBeClickable(dateButton(checkIn)));
//        driver.findElement(dateButton(checkIn)).click();
//        driver.findElement(dateButton(checkOut)).click();
    }

    //Select number of guests
    public void setGuests(int adults, int children){
        driver.findElement(whoButton).click();

        for (int i =0; i<adults; i++){
            driver.findElement(addAdult).click();
        }
        for (int i =0; i<children; i++){
            driver.findElement(addChildren).click();
        }

    }

    public SearchResultsPage submitSearch(){
        driver.findElement(searchButton).click();
        SearchResultsPage resultsPage = new SearchResultsPage(driver);
        resultsPage.waitForResultsToLoad();
        resultsPage.dismissPriceModalIfPresent();
        //return new SearchResultsPage(driver);
        return resultsPage;
    }
}