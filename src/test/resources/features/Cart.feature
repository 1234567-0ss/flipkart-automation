@regression @cart
Feature: Flipkart Shopping Cart
  As a Flipkart shopper
  I want to manage items in my shopping cart
  So that I can review and update my purchase before checkout

  @smoke
  Scenario: Add a product to the cart
    Given I am on the Flipkart homepage
    When I search and add "boAt Rockerz 450" to cart
    Then the product should be added to cart
    And the total price should be displayed

  @smoke
  Scenario: Add a mobile phone to the cart
    Given I am on the Flipkart homepage
    When I search and add "Redmi Note 13" to cart
    Then the product should be added to cart
    And the total price should be displayed

  @regression
  Scenario: Increase item quantity in the cart
    Given I am on the Flipkart homepage
    When I search and add "USB-C Cable" to cart
    And I increase the quantity of the first cart item
    Then the item quantity should be updated

  @regression
  Scenario: Remove a product from the cart
    Given I am on the Flipkart homepage
    When I search and add "Phone Stand" to cart
    And I remove the first item from cart
    Then the cart should be empty

  @regression
  Scenario Outline: Add different products to cart and verify
    Given I am on the Flipkart homepage
    When I search and add "<product>" to cart
    Then the product should be added to cart

    Examples:
      | product             |
      | Wireless Mouse      |
      | Laptop Cooling Pad  |
      | HDMI Cable          |
