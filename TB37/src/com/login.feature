Feature: Demo Web Shop Login

	Scenario: Login Check
			Given Open Browser and navigate to login page
			When User enters the login username as "ssskkk1@gmail.com"
			And User enters the login password as "ssskkk@1"
			And User clicks on login button
			Then Login successful
			
			