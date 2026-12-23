Feature: Demo Web Shop Login

	
	Scenario: Login Check
			Given Open Browser and navigate to login page
			When User enters the login email as "<email>"
			And User enters the login password as "<password>"
			And User clicks on login button
			Then Login successful
			
		Examples:
			| email | password |
			| rppp12@gmail.co.in | 123456 |
			| rppp11@gmail.co.in | 123456 |
			
	