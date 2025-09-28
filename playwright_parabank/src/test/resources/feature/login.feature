
Feature: Login feature Parabank application

	Scenario: Valid Credentials Login
		Given User is on the login page
		When User with valid login creds "abc" and "abc@12345"
		Then User should be logged in successfully
