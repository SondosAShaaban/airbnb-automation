package searchTests;

import base.BaseTests;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.FiltersPage;
import pages.PropertyDetailsPage;
import pages.SearchResultsPage;

import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.Locale;

public class BasicSearchTest extends BaseTests {

    private SearchResultsPage resultsPage;
    int addAdult = 2;
    int addChildren =1;
    int totalGuests = addChildren+addAdult;

    @Test
    public void verifyAppliedFilters(){

        String location = "Rome, Italy";
//        int addAdult = 2;
//        int addChildren =1;
//        int totalGuests = addChildren+addAdult;

        LocalDate checkIn = LocalDate.now().plusWeeks(1);
        LocalDate checkOut = checkIn.plusWeeks(1);

        homePage.setLocation(location);
        homePage.setDuration(checkIn, checkOut);
        homePage.setGuests(addAdult, addChildren);
        resultsPage =  homePage.submitSearch();

        // Verify that the applied filters are correct (in the filters area and search results header).
        String headerText = resultsPage.getSearchResultsHeaderText();
        String locationFilterText = resultsPage.getLocationFilterText();
        String dateText = resultsPage.getDatesFilterText();
        String guestsText = resultsPage.getGuestsFilterText();
        String expectedLocation = "rome";

        //Location assertions
        Assert.assertTrue(headerText.toLowerCase().contains(expectedLocation), "Expected location in header: "
                + expectedLocation + "but location found: " + headerText);

        Assert.assertTrue(locationFilterText.toLowerCase().contains(expectedLocation), "Expected location in filter: "
        + expectedLocation + "but location found: " + locationFilterText);

        //Date Assertions
        String startMonth = checkIn.getMonth().getDisplayName(TextStyle.SHORT, Locale.ENGLISH);
        String endMonth   = checkOut.getMonth().getDisplayName(TextStyle.SHORT, Locale.ENGLISH);
        String startDayStr = String.valueOf(checkIn.getDayOfMonth());
        String endDayStr   = String.valueOf(checkOut.getDayOfMonth());

        Assert.assertTrue(dateText.contains(startMonth), "Expected date text to contain start month '"
                + startMonth +  "' but found: " + dateText);

        Assert.assertTrue(
                dateText.contains(startDayStr), "Expected date text to contain start day '"
                        + startDayStr + "' but found: " + dateText);

        // If there are different months check for end month too
        if (!startMonth.equals(endMonth)) {
            Assert.assertTrue(dateText.contains(endMonth),"Expected date text to contain end month '"
                    + endMonth + "' but found: " + dateText);
        }

        // Check end day
        Assert.assertTrue(dateText.contains(endDayStr), "Expected date text to contain end day '"
                + endDayStr + "' but found: " + dateText);

        //Number of guests assertions
        String expectedGuestNumber = String.valueOf(totalGuests);
        Assert.assertTrue(guestsText.contains(expectedGuestNumber), "Expected guests filter to contains: "
        + expectedGuestNumber + ", number of guests found: " + guestsText);

        //Guest capacity assertions
        Assert.assertTrue(resultsPage.propertiesHaveMinBedRequired(totalGuests), "Some properties do not meet the minimum required number of beds.");


    }


    @Test
    public void verifyBedroomNumberAndPoolAmenity(){
        int minBedroom =5;

        FiltersPage filtersPage = resultsPage.openFilters();
        filtersPage.setMinimumBedrooms(minBedroom);
        filtersPage.selectPoolAmenity();

        SearchResultsPage filteredSearch = filtersPage.applyFilters();

        //Verify that the properties displayed on the first page have at least the number of selected bedrooms.
        Assert.assertTrue(filteredSearch.propertiesHaveMinBedroomsRequired(minBedroom), "Some properties do not meet the minimum required number of bedrooms ");

        //Open first property and verify ‘Pool’ option is displayed in the ‘Amenities’
        PropertyDetailsPage propertyDetails = filteredSearch.openFirstProperty();
        propertyDetails.closeTranslationOnModalIfPresent();
        propertyDetails.scrollToWhatThisPlaceOffers();
        propertyDetails.openAmenitiesModal();
        propertyDetails.scrollToFacilitiesSection();

        Assert.assertTrue(propertyDetails.isPoolListedInFacilities(), "Pool is not listed in amenities");

    }

}
