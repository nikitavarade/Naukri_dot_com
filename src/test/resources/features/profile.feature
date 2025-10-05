@Regression
Feature: Update Naukri Profile
  As a registered Naukri user
  I want to update my profile
  So that recruiters can see my latest information

  Scenario: Update profile details
    Given I am logged into Naukri
    When I navigate to the Profile Page
    And I update my personal details
    Then I should see a success message "Profile updated successfully"
