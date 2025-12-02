Feature: OrangeHRM Basic Functionality

Scenario: Login with valid credentials
  
  	Given Configure the chrome application
  	When Launch OrangeHRM Url
  	And User is on the Login page
    When User enters username on name field
    And User enters password on password field
    And User clicks on Login button
    And User should see the Dashboard page
    And The table column headers should be correct
    And The table rows should load properly
    And I enter username  in search field
    And I click on Search button
    And I should see user in the results
    And I click on Search button
		Then Close the page

 
