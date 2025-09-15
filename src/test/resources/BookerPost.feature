Feature: Bookings endpoint

  Background:
    Given I perform a GET call to the bookings endpoint
    Then I verify that the status code is 200

  Scenario: /booking should create a new booking
    Given I build a booking payload with
      | firstname       | John       |
      | lastname        | Doe        |
      | totalprice      | 111        |
      | depositpaid     | true       |
      | checkin         | 2025-09-01 |
      | checkout        | 2025-09-10 |
      | additionalneeds | Breakfast  |
    When I perform a POST call to the bookings endpoint with the payload
    Then I verify that the status code is 200
    And I verify the booking response matches the payload

  Scenario: /booking should reject booking with empty firstname
    Given I build a booking payload with
      | firstname       |            |
      | lastname        | Doe        |
      | totalprice      | 111        |
      | depositpaid     | true       |
      | checkin         | 2025-09-01 |
      | checkout        | 2025-09-10 |
      | additionalneeds | Breakfast  |
    When I perform a POST call to the bookings endpoint with the payload
    Then I verify that the status code is 400
