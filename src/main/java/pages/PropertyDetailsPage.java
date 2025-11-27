package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class PropertyDetailsPage {
    private WebDriver driver;
    private WebDriverWait wait;
    private JavascriptExecutor js;

    public PropertyDetailsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.js = (JavascriptExecutor) driver;

    }

    private By whatThisPlaceOffersHeader = By.xpath("//h2[contains(.,'What this place offers')]");
    private By showAllAmenitiesButton = By.xpath("//button[.//span[contains(.,'Show all') and contains(.,'amenities')]]");
    private By amenitiesModal = By.cssSelector("div[aria-label=\"What this place offers\"]");
    private By facilitiesSectionHeader = By. xpath("//h2[contains(normalize-space(),'Parking and facilities')]");
    private By poolFacilities = By.xpath("//div[@role='dialog']//div[normalize-space()='Pool']");
    private By translationModal = By.xpath("//div[@role='dialog' and .//div[normalize-space()='Translation on']]");
    private By translationModalCloseButton = By.xpath("//div[@role='dialog' and .//div[normalize-space()='Translation on']]//button[.//span[@data-button-content='true']]");

    public void closeTranslationOnModalIfPresent() {
        try {

            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(10));
            shortWait.until(ExpectedConditions.visibilityOfElementLocated(translationModal));

            WebElement closeBtn = driver.findElement(translationModalCloseButton);
            closeBtn.click();

            shortWait.until(ExpectedConditions.invisibilityOfElementLocated(translationModal));
        } catch (TimeoutException e) {

        }
    }

    private WebElement scrollIntoView(By locator){
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", element);
        return element;
    }

    // Scroll to what this place offers section
    public void scrollToWhatThisPlaceOffers() {
        scrollIntoView(whatThisPlaceOffersHeader);
    }

    public void openAmenitiesModal() {
        WebElement showAllButton = wait.until(ExpectedConditions.elementToBeClickable(showAllAmenitiesButton));
        showAllButton.click();

        // wait until the modal appears
        wait.until(ExpectedConditions.visibilityOfElementLocated(amenitiesModal));
    }
    public void scrollToFacilitiesSection() {
        scrollIntoView(facilitiesSectionHeader);
    }
    public boolean isPoolListedInFacilities() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(poolFacilities));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }





}
