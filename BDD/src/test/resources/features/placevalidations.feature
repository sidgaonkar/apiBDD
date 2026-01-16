Feature: Place Validations
  As a user
  I want to validate place information
  So that I can ensure data quality

  Scenario: Validate place name is not empty
    Given I have a place with name "New York"
    When I validate the place
    Then the place name should not be empty

  Scenario: Validate place coordinates
    Given I have a place with latitude "40.7128" and longitude "-74.0060"
    When I validate the place coordinates
    Then the coordinates should be valid
