Feature: Calculate Invoice amount
	
Scenario: Invoice amount - possible combinations
	Given user is on invoioce page
	When user enter invoice amount "<InvoiceAmount>"
	When user enter tax amount "<TaxAmount>"
	And uer clicks calculate button
	Then user gets "<TotalAmount>"
	
	Examples:
			| InvoiceAmount    | TaxAmount    | TotalAmount   |
			| 100    		   | 50   		  | 150   	      |
			| 200		       | 10.5    	  | 210.5         |     
	