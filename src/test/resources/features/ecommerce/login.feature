@slow
Feature: Login
  Scenario: Login failed 1
    Given I'm "A"
    And I'm on "Login" page
    Given I logging with username and password
    When I submit form
    Then I'll see the error "Epic sadface: Username and password do not match any user in this service"

  Scenario: Login failed 2
    Given I'm "B"
    And I'm on "Login" page
    Given I logging with username and password
    When I submit form
    Then I'll see the error "Epic sadface: Sorry, this user has been locked out."

  Scenario: Login failed 3
    Given I'm "A"
    And I'm on "Login" page
    Given I logging with username and password
    When I submit form
    Then I'll see the error "Epic sadface: Username and password do not match any user in this service"

  Scenario: Login failed 4
    Given I'm "B"
    And I'm on "Login" page
    Given I logging with username and password
    When I submit form
    Then I'll see the error "Epic sadface: Sorry, this user has been locked out."

  Scenario: Login successfully 3
    Given I'm "C"
    And I'm on "Login" page
    Given I logging with username and password
    When I submit form
    Then I'll see the product page