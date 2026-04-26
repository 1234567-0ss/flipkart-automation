@regression @wishlist
Feature: Flipkart Wishlist
  As a Flipkart user
  I want to save products to my wishlist
  So that I can revisit and purchase them later

  @smoke
  Scenario: Add a product to the wishlist
    Given I am on the Flipkart homepage
    When I add "Kindle Paperwhite" to wishlist
    And I navigate to my wishlist
    Then the product should be in my wishlist

  @regression
  Scenario: Move a wishlist item to the cart
    Given I am on the Flipkart homepage
    When I add "Bluetooth Speaker" to wishlist
    And I navigate to my wishlist
    And I move the first wishlist item to cart
    Then the moved item should appear in cart

  @regression
  Scenario: Remove a product from the wishlist
    Given I am on the Flipkart homepage
    When I add "Fitness Band" to wishlist
    And I navigate to my wishlist
    And I remove the first item from my wishlist
    Then my wishlist should be empty

  @regression
  Scenario Outline: Add multiple products to wishlist
    Given I am on the Flipkart homepage
    When I add "<product>" to wishlist
    And I navigate to my wishlist
    Then the product should be in my wishlist

    Examples:
      | product            |
      | Smart LED Bulb     |
      | Yoga Mat           |
