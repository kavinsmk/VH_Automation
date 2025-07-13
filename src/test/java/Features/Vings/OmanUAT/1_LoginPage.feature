Feature: Login Oman UAT vings Application

  @Sanity
  Scenario: Login to the application

    Given User lands on UAT Login page
    And User enter the credentials
    When User clicks on Login button
    Then User lands on home page