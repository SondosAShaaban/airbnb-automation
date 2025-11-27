airbnb-automation/
 └── src
     ├── main/java/pages
     │     ├── HomePage.java
     │     ├── SearchResultsPage.java
     │     ├── FiltersPage.java
     │     └── PropertyDetailsPage.java
     │
     └── test/java/searchTests
           └── BasicSearchTest.java
           
pages/ contains page classes that handle UI interactions.
searchTests/ contains the main test class.
BaseTests handles WebDriver setup/teardown.

*Automated Test Scenarios*
  Test 1: verifyAppliedFilters
  Verifies that:
  1. Location, dates, and guest filters match the selected input.
  2. Dates displayed in the header are correct.
  3. Guest count matches.
  4. All properties on the first page have minimum capacity requirement of beds
  Note: usually fails bec there is lways at least 1 property that does not meet the criteria

  Test 2: verifyBedroomNumberAndPoolAmenity
  After applying filters:
  1. Sets minimum 5 bedrooms and selects the Pool amenity.
  2. Verifies all shown properties have at least the selected number of bedrooms.
  3. Opens the first property in a new tab.
  4. Confirms Pool appears inside the Amenities → Parking and facilities section.

Pop-ups / Modals Handled
Airbnb can show dynamic popups such as:
1.“Got it” price modal
2.“Translation on” modal
These have been handled but 
These specific cases have been handled; however, Airbnb may introduce new or unexpected pop-ups that could temporarily interfere with test execution.


