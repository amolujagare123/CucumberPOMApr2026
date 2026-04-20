package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.junit.Assert;
import pages.SearchResultPage;

import java.time.Duration;
import java.util.ArrayList;

import static stepdefinitions.SharedSD.getDriver;

public class Bookings {

SearchResultPage searchResultPage = new SearchResultPage();

    @Given("I am on default locations search result screen")
    public void i_am_on_default_locations_search_result_screen() {

        getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

        try {
            searchResultPage.clickCrossBtn();
        }
        catch (Exception e)
        {

        }
    }
    @Then("I verify {string} is within the search result")
    public void i_verify_is_within_the_search_result(String expectedHotel) {

        ArrayList<String> hotelList = searchResultPage.getHotelList();
        boolean result = false;
        for (String hotel:hotelList)
        {
            System.out.println(hotel);

            if(hotel.contains(expectedHotel))
            {
                result = true;
            }
        }

        Assert.assertTrue(expectedHotel+" : This hotel is not in the hotel list",result);

    }


}
