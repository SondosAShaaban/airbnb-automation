package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class FiltersPage {
    private WebDriver driver;
    private WebDriverWait wait;
    private JavascriptExecutor js;
    public FiltersPage(WebDriver driver) {

        this.driver =  driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.js = (JavascriptExecutor) driver;

    }

    //private By filtersHeader = By.cssSelector("");
    private By bedroomLabel = By.id("stepper-filter-item-min_bedrooms-row-title");
    private By addBedroomsButton = By.cssSelector("button[data-testid=\"stepper-filter-item-min_bedrooms-stepper-increase-button\"]");
    private By amenitiesSectionHeader = By.xpath("//h2[contains(text(),'Amenities')]");
    private By showMore = By.cssSelector("button[aria-label=\"Show more amenities\"]");
    //private By poolAmenity = By.id("filter-item-amenities-7");
    private By poolAmenity = By.xpath("//button[.//span[normalize-space()='Pool']]");
    private By showPlacesButton = By.xpath("//a[contains(.,'Show') and contains(.,'places')]");


    private WebElement scrollIntoView(By locator){
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", element);
        return element;
    }

    public void setMinimumBedrooms(int minBedrooms){
        scrollIntoView(bedroomLabel);
        for (int i=0; i< minBedrooms; i++){
            WebElement addBedrooms = wait.until(ExpectedConditions.elementToBeClickable(addBedroomsButton));
            addBedrooms.click();
        }
    }
    public void selectPoolAmenity(){
        scrollIntoView(amenitiesSectionHeader);
        WebElement showMoreButton = wait.until(ExpectedConditions.elementToBeClickable(showMore));
        showMoreButton.click();

        WebElement poolButton = wait.until(ExpectedConditions.elementToBeClickable(poolAmenity));
        poolButton.click();

    }
    public SearchResultsPage applyFilters(){
        WebElement showPlaces = wait.until(ExpectedConditions.elementToBeClickable(showPlacesButton));
        showPlaces.click();

        SearchResultsPage resultsPage = new SearchResultsPage(driver);
        resultsPage.waitForResultsToLoad();
        return resultsPage;
    }


}
