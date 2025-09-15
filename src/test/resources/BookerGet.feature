Feature: Bookings endpoint

  Background:
    Given I perform a GET call to the bookings endpoint
    Then I verify that the status code is 200


  Scenario: /booking should return all bookings
    And I verify the list is not empty
    And I verify the first element has key "bookingid"

  Scenario: /booking/{id} should return booking detail
    Given I perform a GET call to the bookings endpoint
    And I store the first booking id
    When I perform a GET call to the booking endpoint with the stored id
    Then I verify that the status code is 200
    And I verify the response has keys
      | firstname   | lastname | totalprice | depositpaid | bookingdates |
    And I verify the path "bookingdates" has keys
      | checkin | checkout |

  Scenario: /booking/{id} should return Not Found for invalid id
    Given I perform a GET call to the booking endpoint with id "20000"
    Then I verify that the status code is 404
    And I verify the response body is "Not Found"


