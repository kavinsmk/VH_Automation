Feature: Login Vings Application

  @Sanity
  Scenario: Login to the application

    Given User lands on Dev Login page
    And User enter the credentials
    When User clicks on Login button
    Then User lands on home page