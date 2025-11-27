package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class SearchResultsPage {
    private WebDriver driver;
    private WebDriverWait wait;

    public SearchResultsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }


    private By searchResultsHeader = By.cssSelector("span[data-testid=\"stays-page-heading\"]");
    private By locationFilter = By.cssSelector("button[data-testid=\"little-search-location\"]");
    //private By datesFilter = By.cssSelector("button[data-testid='little-search-date']");
    private By datesFilter = By.xpath("//button[@data-testid='little-search-date']//div");
    private By guestsFilter = By.cssSelector("button[data-testid=\"little-search-guests\"]");

    private By propertyCards = By.cssSelector("div[data-testid=\"card-container\"]");
    private By filtersButton = By.cssSelector("button[data-testid=\"category-bar-filter-button\"]");
    private By priceGotItButton = By.xpath("//button[normalize-space()='Got it']");
    //private By numberOfBeds = By.xpath(".//span[contains(text(),'beds')]");


    //Verify that the applied filters are correct (in the filters area and search results header).
    public void waitForResultsToLoad(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(propertyCards));
    }
    public String getSearchResultsHeaderText(){
        return driver.findElement(searchResultsHeader).getText();
    }
    public String getLocationFilterText(){
        return driver.findElement(locationFilter).getText();
    }
    public String getDatesFilterText(){
        return driver.findElement(datesFilter).getText();
    }

    public String getGuestsFilterText(){
        return driver.findElement(guestsFilter).getText();
    }

public void dismissPriceModalIfPresent() {
    try {
        WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(6));

        WebElement gotIt = shortWait.until(
                ExpectedConditions.elementToBeClickable(priceGotItButton)
        );
        gotIt.click();

        shortWait.until(ExpectedConditions.invisibilityOfElementLocated(priceGotItButton));

    } catch (TimeoutException | NoSuchElementException | StaleElementReferenceException ignored) {
    }
}


    //Get number of beds inside a property card
    private int getBedsNumber(WebElement card) {
        try {
            WebElement bedSpan = card.findElement(By.xpath(".//span[contains(text(), 'beds')]"));
            String text = bedSpan.getText();
            return Integer.parseInt(text.split(" ")[0]); // take first word
        } catch (Exception e) {
            return 0;
        }
    }

/*
Verify that the properties displayed on the first page can accommodate at least the selected number of guests.
**Note: if any property provides fewer beds than required, this method returns false and the test fails.
 */
public  boolean propertiesHaveMinBedRequired(int totalGuests){
    int requiredNumberOfBed = totalGuests;
    List<WebElement> cards = driver.findElements(propertyCards);
    for(WebElement card: cards) {
        int bedsNumber = getBedsNumber(card);
        if (bedsNumber < requiredNumberOfBed) {
            System.out.println("Property does not have required number of bedsNumber. Required number of bedsNumber: " + requiredNumberOfBed
                    + ". Beds found: " + card.getText());
            return false;
        }
    }
    return true;

}


    //open Filters
    public FiltersPage openFilters(){
    wait.until(ExpectedConditions.elementToBeClickable(filtersButton));
    driver.findElement(filtersButton).click();
    return new FiltersPage(driver);
    }

    private int getBedroomsNumber(WebElement card){
        try {
            WebElement bedroomSpan = card.findElement(By.xpath(".//span[contains(text(),'bedroom')]"));
            String text = bedroomSpan.getText().toLowerCase();
            return Integer.parseInt(text.split(" ")[0]); // take first word
        } catch (Exception e) {
            return 0;
        }
    }

    //Verify that the properties displayed on the first page have at least the number of selected bedrooms.
    public boolean propertiesHaveMinBedroomsRequired(int minBedrooms){
    List<WebElement> cards = driver.findElements(propertyCards);

    for(WebElement card:cards){
        int bedrooms = getBedroomsNumber(card);
        if(bedrooms<minBedrooms){
            System.out.println("Property does not have min bedrooms required. Required bedrooms: "
            +minBedrooms + ", Bedrooms found: " + card.getText());
            return false;
        }
    }
    return true;
    }

    public PropertyDetailsPage openFirstProperty(){
    wait.until(ExpectedConditions.visibilityOfElementLocated(propertyCards));
    WebElement firstCard = driver.findElements(propertyCards).getFirst();
    String originalWindowHandle = driver.getWindowHandle();
    firstCard.click();
    wait.until(driver -> driver.getWindowHandles().size() > 1);
        for (String handle : driver.getWindowHandles()) {
            if (!handle.equals(originalWindowHandle)) {
                driver.switchTo().window(handle);
                break;
            }
        }
        return new PropertyDetailsPage(driver);
    }



}



