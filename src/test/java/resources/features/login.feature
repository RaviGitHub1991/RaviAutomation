Feature: Login Functionality
As a user 
I want to login my account 
So that can access protected feature

  Scenario: Successful login
    Given I am on the login page
    When I enter the valid credentials
    And I check the login button
    Then I should be redirected to the dashboard
    And the URL should contains 'home'
