Feature: User Login to Patient Portal

  Background:
    Given the user is on the Patient Portal login page

  @smoke @login
  Scenario: Login page displays all required elements
    Then the username field should be visible
    And the password field should be visible
    And the Sign In button should be visible
    And the Forgot Password link should be visible

  @regression @login @negative
  Scenario Outline: Unsuccessful login with invalid credentials
    When the user enters username "<username>" and password "<password>"
    And clicks the Sign In button
    Then an error message should be displayed

    Examples:
      | username     | password     |
      | invalid_user | WrongPass123 |
      |              | 			    |
      | pat1	     |  password    |
      |              |              |

  @regression @login @navigation
  Scenario: Navigate to Forgot Password page
    When the user clicks on the Forgot Password link
    Then the user should be navigated to the forgot password page
