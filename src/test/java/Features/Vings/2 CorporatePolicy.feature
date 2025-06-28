Feature: Corporate policy Creation
  Scenario: Batch Entry Creation
    Given User navigate to Corporate policy screen
    And User click on Add
    And User Selects Product Branch and Category
    And User selects Corporate
    And User click on the 1st save

    Scenario: Fill policy details
      Given Enter policy start date
      And Enter Policy issue date
      And Select Source of Business
      And Enter Intermediary Commission
      And Select Policy Network type
      And Enter Basic Health premium
      And Enter Loading premium
      And Enter All Premium details
      And Select Refund condition
      And Select Credit note duration
      And Enter Maternity age band
      And Enter TPA fees
      And Enter Administrative Cost
      And Enter Assist America
      And Enter Dhamani Fees Insurance Levy Emergency Treatment Fees for Visitors VAT
      And Enter Policy fees
      When User click on Save in policy details screen
      Then All details should be saved  




