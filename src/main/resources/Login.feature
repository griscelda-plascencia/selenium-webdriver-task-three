Feature: Login functionality

  @Functional
  Scenario: Successful login
    Given I am on the login page
    When I login with username "tomsmith" and password "SuperSecretPassword!"
    Then I should see the success message