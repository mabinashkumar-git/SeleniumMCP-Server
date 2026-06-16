Feature: AutomationExercise - Signup

@automationexercise @signup
  Scenario: Successful user signup, account creation and logout
    Given the user is on the AutomationExercise home page
    When the user navigates to Signup Login
    And the user provides name "Abinash Kumar Mallick" and a unique email
    And the user fills account information with password "Testing@1234856" and DOB "20","January","1994"
    And the user fills address information with first name "Abinash", last name "Mallick", address "Kondapur, Hyderabad, Telangana", country "India", state "Telangana", city "Hyderabad", zipcode "500084", mobile "7896541230"
    And the user submits the Create Account form
    Then the account should be created with header "Account Created!"
    And the user clicks Continue and then Logout
