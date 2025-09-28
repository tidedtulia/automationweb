@slow
Feature: Product
  Scenario: Add Item to card
    Given I'm "C"
    And I've logged successfully
    When I add an item with name 'Sauce Labs Backpack'
    Then the total item is 1

  Scenario: Remove Item from card
    Given I'm "C"
    And I've logged successfully
    And I add an item with name 'Sauce Labs Backpack'
    When I remove an item with name 'Sauce Labs Backpack'
    Then the total item is 0

  Scenario: View a product detail
    Given I'm 'C'
    And I've logged successfully
    When I click on the item has name 'Sauce Labs Onesie'
    Then I see information of item
      |name|description|price|
      |Sauce Labs Onesie|Rib snap infant onesie for the junior automation engineer in development. Reinforced 3-snap bottom closure, two-needle hemmed sleeved and bottom won't unravel.|7.99|