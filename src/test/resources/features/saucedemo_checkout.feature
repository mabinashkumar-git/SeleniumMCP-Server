Feature: SauceDemo - Login, Add to Cart and Checkout

  As a registered SauceDemo user
  I want to validate the login page credentials hint, log in, add products
  to my cart and complete the checkout process
  So that the end-to-end purchase flow is verified

  Background:
    Given user opens the browser and launches the SauceDemo application

  @e2e @smoke @checkout
  Scenario: Validate end-to-end purchase flow on SauceDemo
    Then user validates that "standard_user" is listed as a suggested username
    And user validates that "secret_sauce" is displayed as the password for all users
    When user logs in with username "standard_user" and password "secret_sauce"
    Then user should land on the Products page with header "Swag Labs"
    When user adds the following products to cart:
      | Sauce Labs Bolt T-Shirt |
      | Sauce Labs Bike Light   |
    Then the cart icon should display "2" items
    When user clicks on the cart icon
    Then user should land on the "Your Cart" page
    And user validates the added products are present in the cart and calculates the total price
    When user clicks on the "Checkout" button
    And user enters checkout details with first name "Abinash", last name "Mallick" and postal code "500084"
    And user clicks on the "Continue" button
    Then the item total excluding tax should match the calculated cart total
    When user clicks on the "Finish" button
    Then the success message "Thank you for your order!" should be displayed
    When user clicks on the "Back Home" button and waits for 10 seconds
    Then user should land on the Products page again
