Feature: Login functionality

  Scenario: Valid login
    Given User is on home page
    When User clicks on login link
    And User enters username and password
    Then User should see dashboard
