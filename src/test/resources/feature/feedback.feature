Feature: Feedback functionality in Online Banking

  Scenario: Submit feedback with valid details
    Given User is home page
    When User clicks feedback link
    And User enters valid name, email address, subject, and question or comment and clicks on Submit button
    Then Feedback should be submitted successfully