Feature: Infinite Scroll

  @Regression
  Scenario: Load and print recent paragraphs
    Given I am on the infinite scroll page
    When I scroll down 10 times using Actions and JavaScript
    Then I should see at least 10 paragraphs loaded
    And I print the text of the 10 most recent paragraphs