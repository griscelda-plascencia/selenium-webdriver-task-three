Feature: Book Search

  @Smoke
  Scenario: Search for a book and validate results
    Given I am on the books page
    When I search for "The Lord of the Rings"
    Then I should see at least one result containing "The Lord of the Rings"