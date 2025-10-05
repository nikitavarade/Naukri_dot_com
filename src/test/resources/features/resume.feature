@Regression @Smoke
Feature: Upload Resume
  As a Naukri user
  I want to upload my updated resume
  So that my profile is always up to date

  Scenario: Upload a new resume
    Given I am logged into Naukri
    When I navigate to the Resume Upload Page
    And I upload my resume "Nikita_Varade_Resume.pdf"
    Then I should see a confirmation message "Resume uploaded successfully"
