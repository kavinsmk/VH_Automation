Feature: Preauth Creation

  Scenario: Check Eligibility
    Given User is on Provider login screen
    And User clicks on Proceed
    And User lands on CHeck Eligibility screen
    And User enters the Member id
    When User Clicks on Check Eligibility button
  #  Then User selects the member from the list
  #  When User clicks the Check Eligibility
    Then User lands on ELIGIBILITY CHECK screen
    And User checks the Eligibility result
    And User clicks on proceed button


    Scenario: Creating Preauth
      Given User lands on Online Pre-Approval screen
      And Enter Admission date
      And Select doctor
      And Enter Complaints and Duration
      And Enter Diagnosis Code and Duration
      And Click on Add for ICD
      And Enter Activity Code and Quantity
      And Click on Add for Activity
      When User click on Submit
      Then Preauth should be created
