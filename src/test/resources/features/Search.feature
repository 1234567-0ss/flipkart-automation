@regression @search
Feature: Flipkart Product Search
  As a Flipkart shopper
  I want to search for products
  So that I can quickly find items I want to buy

  @smoke
  Scenario: Search for a smartphone returns results
    Given I am on the Flipkart homepage
    When I search for product "iPhone 15"
    Then search results should be displayed
    And I should see at least 1 products

  @smoke
  Scenario: Search for laptops returns results
    Given I am on the Flipkart homepage
    When I search for product "Dell Laptop"
    Then search results should be displayed
    And I should see at least 1 products

  @regression
  Scenario: Sort search results by Price Low to High
    Given I am on the Flipkart homepage
    When I search for product "Samsung TV"
    And I sort results by "price low to high"
    Then results should be sorted accordingly

  @regression
  Scenario: Sort search results by Price High to Low
    Given I am on the Flipkart homepage
    When I search for product "Samsung TV"
    And I sort results by "price high to low"
    Then results should be sorted accordingly

  @regression
  Scenario: Sort search results by Rating
    Given I am on the Flipkart homepage
    When I search for product "Wireless Headphones"
    And I sort results by "rating"
    Then results should be sorted accordingly

  @regression
  Scenario: Sort search results by Popularity
    Given I am on the Flipkart homepage
    When I search for product "Smart Watch"
    And I sort results by "popularity"
    Then results should be sorted accordingly

  @regression
  Scenario Outline: Search for multiple popular product categories
    Given I am on the Flipkart homepage
    When I search for product "<product>"
    Then search results should be displayed

    Examples:
      | product              |
      | Nike Running Shoes   |
      | Sony Headphones      |
      | Apple Watch          |
      | Adidas T-Shirt       |
      | boAt Earphones       |
