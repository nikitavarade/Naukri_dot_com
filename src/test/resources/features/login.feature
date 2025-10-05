Feature: Naukri Login and Resume Upload

  Scenario: Login, upload resume, and logout
    Given user is on the login page
    When user logs in with valid credentials
    And user uploads a resume
    Then user logs out successfully
