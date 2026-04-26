@regression @login
Feature: Flipkart Login
  As a Flipkart user
  I want to log in to my account
  So that I can access my orders, wishlist, and personalised features

  Background:
    Given I navigate to Flipkart homepage
    And I click on the Login button

  @smoke
  Scenario: Successful login with valid credentials
    When I enter email "valid_user@gmail.com" and password "ValidPass@123"
    Then I should be logged in successfully

  @negative
  Scenario: Login with incorrect password
    When I enter invalid email "valid_user@gmail.com" and invalid password "WrongPass@999"
    Then I should see invalid credentials error

  @negative
  Scenario: Login with unregistered email
    When I enter invalid email "notregistered_xyz@test.com" and invalid password "SomePass@123"
    Then I should see a login error message

  @negative
  Scenario: Login with blank password
    When I enter email "valid_user@gmail.com" and leave password blank
    Then I should see a login error message

  @smoke @negative
  Scenario Outline: Login with multiple invalid credential combinations
    When I enter invalid email "<email>" and invalid password "<password>"
    Then I should see a login error message

    Examples:
      | email                      | password       |
      | baduser1@test.com          | wrongpass1     |
      | baduser2@example.com       | Incorrect@456  |
      | test.invalid@nowhere.com   | NoMatch@789    |
