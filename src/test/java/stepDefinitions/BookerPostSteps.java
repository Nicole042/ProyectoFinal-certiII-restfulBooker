package stepDefinitions;

import com.fasterxml.jackson.databind.ObjectMapper;
import entities.Booker;
import entities.BookingDates;
import java.util.Map;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;

import static org.hamcrest.core.IsEqual.equalTo;
import static org.hamcrest.core.IsNull.notNullValue;


public class BookerPostSteps {
    private Booker bookingPayload;
    private String bookingPayloadJson;

    Response response;

    @Given("I build a booking payload with")
    public void iBuildABookingPayloadWith(io.cucumber.datatable.DataTable table) throws Exception {
        Map<String, String> data = table.asMap(String.class, String.class);

        BookingDates dates = new BookingDates();
        dates.setCheckin(data.get("checkin"));
        dates.setCheckout(data.get("checkout"));

        bookingPayload = new Booker();
        bookingPayload.setFirstname(data.get("firstname"));
        bookingPayload.setLastname(data.get("lastname"));
        bookingPayload.setTotalprice(Integer.parseInt(data.get("totalprice")));
        bookingPayload.setDepositpaid(Boolean.parseBoolean(data.get("depositpaid")));
        bookingPayload.setBookingdates(dates);
        bookingPayload.setAdditionalneeds(data.get("additionalneeds"));

        bookingPayloadJson = new ObjectMapper().writeValueAsString(bookingPayload);
    }

    @When("I perform a POST call to the bookings endpoint with the payload")
    public void iPerformAPostCallToTheBookingsEndpointWithThePayload() {
        response = utils.Request.post(constants.BookerEndPoints.CREATE_BOOKING, bookingPayloadJson);
    }

    @And("I verify the booking response matches the payload")
    public void iVerifyTheBookingResponseMatchesThePayload() {
        response.then().assertThat().body("bookingid", notNullValue());
        response.then().assertThat().body("booking.firstname", equalTo(bookingPayload.getFirstname()));
        response.then().assertThat().body("booking.lastname", equalTo(bookingPayload.getLastname()));
        response.then().assertThat().body("booking.totalprice", equalTo(bookingPayload.getTotalprice()));
        response.then().assertThat().body("booking.depositpaid", equalTo(bookingPayload.isDepositpaid()));
        response.then().assertThat().body("booking.bookingdates.checkin", equalTo(bookingPayload.getBookingdates().getCheckin()));
        response.then().assertThat().body("booking.bookingdates.checkout", equalTo(bookingPayload.getBookingdates().getCheckout()));
        response.then().assertThat().body("booking.additionalneeds", equalTo(bookingPayload.getAdditionalneeds()));
    }
}
