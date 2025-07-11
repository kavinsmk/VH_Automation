Feature: Corporate policy Creation

  @Sanity
  Scenario: Batch Entry Creation
    Given User navigate to Corporate policy screen
    #And enters to the policy details
    And User click on Add
    And User Selects Product Branch and Category
    And User selects Corporate
    And User click on the 1st save


    @Sanity
    Scenario: Fill policy details
      Given Enter Pricing Quotation No
      And Enter policy start date
      And Enter Policy issue date
      And Select Source of Business
      And Select Policy Network type
      And Enter All Premium
      And Enter Basic Health premium
      And Enter Loading premium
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
     # When User Click on Promote icon
      #Then Policy should be promoted
      #Then Policy No should be generated


  Scenario: Member Creation
    Given User navigates to Members screen
    And User clicks on Add new member
    And Use creates New employee
    And User Adding a dependent




