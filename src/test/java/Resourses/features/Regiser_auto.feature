@Registration
Feature: User Registration Functionality

  Scenario Outline: Register a new user with various data sets
    Given I am on the Signup-Login page
    When I enter name "<name>" and signup email "<email>"
    And I click the Signup button
    Then I should see the registration form
    And I fill the rest of details: "<password>", "<day>", "<month>", "<year>", "<first_name>", "<last_name>", "<address>", "<country>", "<state>", "<city>", "<zipcode>", "<mobile>"
    And I click Create Account button
    Then I verify account created "Account Created!"

    @ValidRegister
    Examples:
      | name    | email             | expected_result | password | day | month | year | first_name | last_name | address | country | state | city | zipcode | mobile |
      | Ibrahim | hema2036@test.com | success         | 123456   | 10  | May   | 1995 | Ibrahim    | Maher     | Cairo   | India   | Giza  | Nozha| 11511   | 012345 |

    @InvalidRegister
    Examples:
      | name    | email             | expected_result | password | day | month | year | first_name | last_name | address | country | state | city | zipcode | mobile |
      | Ibrahim | hema2036@test.com | already_exists  | 123456   | 10  | May   | 1995 | Ibrahim    | Maher     | Cairo   | India   | Giza  | Nozha| 11511   | 012345 |

  @ValidLogin
  Scenario Outline: Login with existing user credentials
    Given I am on the Signup-Login page
    When I enter login email "<email>" and login password "<password>"
    And I click the login button
    Then I verify user is logged in as "<name>"

    Examples:
      | email             | password | name    |
      | hema2036@test.com | 123456   | Ibrahim |
  @InvalidLogin
  Scenario Outline: Login with incorrect credentials
    Given I am on the Signup-Login page
    When I enter login email "<email>" and login password "<password>"
    And I click the login button
    Then I should see error message "Your email or password is incorrect!"

    Examples:
      | email             | password |
      | wrong@test.com    | 123456   |
      | hema2036@test.com | 000000   |