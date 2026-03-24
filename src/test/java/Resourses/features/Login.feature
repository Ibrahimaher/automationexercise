  Feature: Login Functionality

    Scenario Outline: Successful login with different data
      Given I am on the login page
      When I enter username "<username>"
      And I enter password "<password>"
      And I click the login button
      Then I should logged in

      Examples:
      | username  |password           |
      | tomsmith   |SuperSecretPassword!|
      | user1     | password123       |
      | admin     | Admin@123         |