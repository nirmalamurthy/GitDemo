Feature: Sample feature to demonstrate extent reporting

  @smoke @regression
  Scenario: Successful scenario
    Given I have a working system
    When I perform a successful action
    Then I should see success

  @smoke
  Scenario: Failing scenario
    Given I have a working system
    When I perform a failing action
    Then I should see failure
