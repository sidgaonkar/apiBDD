Feature: Validating place API's

Scenario: Verify if place is being succesfully added using AddPlaceApi
    Given Add place Payload
    When user calls "AddPlaceApi" with http post request
    Then the API call is success with status code 200
    And "status" in response is "OK"
    