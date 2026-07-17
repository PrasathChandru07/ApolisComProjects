Feature:  User Registration

Scenario:user registration wih different data
	Given User is on registration page
	When user enters following user details
		| Tom | parker | tom@gmail.com | 011-13579 | Bldg1 | 12345 | Delhi |
		| Jim | walker | jim@gmail.com | 022-24680 | Bldg2 | 67890 | New York |
		| Harry | Roberts | har@gmail.com | 033-13579 | Bldg3 | 13131 | Mumbai |
	Then user registration should be successful 
	
Scenario:user registration wih different data having columns
	Given User is on registration page
	When user enters following user details having columns
		| FirstName | LastName | Email | Phn | Address | Zip | City | 
		| Tom | parker | tom@gmail.com | 011-13579 | Bldg1 | 12345 | Delhi |
		| Jim | walker | jim@gmail.com | 022-24680 | Bldg2 | 67890 | New York |
		| Harry | Roberts | har@gmail.com | 033-13579 | Bldg3 | 13131 | Mumbai |
	Then user registration should be successful 
		
	
 