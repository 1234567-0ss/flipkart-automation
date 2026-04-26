@regression @purchase
Feature: Flipkart Purchase Flow
  As a logged-in Flipkart user
  I want to purchase products
  So that I can receive items I need

  @smoke
  Scenario: Navigate to checkout after adding to cart
    Given I am on the Flipkart homepage
    When I add "boAt Airdopes 141" to cart and proceed to checkout
    Then I should be on the checkout page

  @smoke
  Scenario: Use Buy Now to go directly to checkout
    Given I am on the Flipkart homepage
    When I click Buy Now for "JBL Compact Speaker"
    Then I should be on the checkout page

  @regression
  Scenario: Verify address section is displayed at checkout
    Given I am on the Flipkart homepage
    When I add "Wireless Keyboard" to cart and proceed to checkout
    Then I should be on the checkout page
    And I should see address selection options

  @regression
  Scenario: End-to-end checkout with saved address and COD
    Given I am on the Flipkart homepage
    When I add "USB Hub 4-Port" to cart and proceed to checkout
    Then I should be on the checkout page
    And I should see address selection options
    When I select a saved delivery address
    And I select COD as payment method
    And I continue to the payment step
    Then I should be on the checkout page

  @regression
  Scenario Outline: Buy Now flow for multiple products
    Given I am on the Flipkart homepage
    When I click Buy Now for "<product>"
    Then I should be on the checkout page

    Examples:
      | product              |
      | Bluetooth Speaker    |
      | Smartwatch           |
