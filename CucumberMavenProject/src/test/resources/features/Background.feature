Feature: My Amazon Order

Scenario: Check Previous order details
	Given a register user exists
	Given user is on amazon login page
	When user enter username
	And user enter password
	And user click on sigin-in button
	Then user navigates to order page
	When user click on order link
	Then user check the pervious order details
	
Scenario:  Check Open order details
	When user click on open order link
	Then user check the open order details

Scenario:  Check Cancelled order details
	When user click on cancelled order link
	Then user check the cancelled order details

	
                                                                                        