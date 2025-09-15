package stepDefinitions;

import constants.BookerEndPoints;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import java.util.List;
import io.restassured.response.Response;
import utils.Request;

import static org.hamcrest.Matchers.*;

public class BookerGetSteps {

    private Response response;
    private String storedId;

    @Given("I perform a GET call to the bookings endpoint")
    public void iPerformAGetCallToTheBookingsEndpoint() {
        response = Request.get(BookerEndPoints.GET_BOOKINGS);
    }

    @Then("I verify that the status code is {int}")
    public void iVerifyThatTheStatusCodeIs(Integer statusCode) {
        response.then().assertThat().statusCode(statusCode);
    }

    @And("I verify the list is not empty")
    public void iVerifyTheListIsNotEmpty() {
        response.then().assertThat().body("size()", greaterThan(0));
    }

    @And("I verify the first element has key {string}")
    public void iVerifyTheFirstElementHasKey(String key) {
        response.then().assertThat().body("[0]", hasKey(key));
    }

    @And("I verify the response has keys")
    public void iVerifyTheResponseHasKeys(DataTable table) {
        List<String> keys = table.asLists().stream().flatMap(List::stream).toList();
        for (String key : keys) {
            response.then().assertThat().body("$", hasKey(key));
        }
    }

    @And("I verify the path {string} has keys")
    public void iVerifyThePathHasKeys(String path, DataTable table) {
        List<String> keys = table.asLists().stream().flatMap(List::stream).toList();
        for (String key : keys) {
            response.then().assertThat().body(path, hasKey(key));
        }
    }

    @And("I store the first booking id")
    public void iStoreTheFirstBookingId() {
        int id = response.jsonPath().getInt("[0].bookingid");
        storedId = Integer.toString(id);
    }

    @When("I perform a GET call to the booking endpoint with the stored id")
    public void iPerformAGetCallToTheBookingEndpointWithTheStoredId() {
        response = utils.Request.getById(constants.BookerEndPoints.GET_BOOKING, storedId);
    }

    @And("I verify the response body is {string}")
    public void iVerifyTheResponseBodyIs(String expected) {
        response.then().assertThat().body(equalTo(expected));
    }

    @Given("I perform a GET call to the booking endpoint with id {string}")
    public void iPerformAGetCallToTheBookingEndpointWithId(String id) {
        response = utils.Request.getById(constants.BookerEndPoints.GET_BOOKING, id);
    }

}
