Feature: Validate user creation using post API

@PostAPI 
Scenario: trigger the POST API with valid requestbody parameters. 
	Given Enter NAME and JOB in request body 
	When Sent the request payload to endpoint 
	Then Validate Statuscode 
	And Validate responsebody parameters 
	And Create the Log File 
	
@PostAPIDataDriven 
Scenario Outline:
Trigger the Post API with valid request body parameters For Multiple Data Sets 
	Given Enter "<Name>" and "<Job>" in request body 
	When Sent the request payload to endpoint 
	Then Validate Statuscode 
	And Validate responsebody parameters 
	And Create the Log File for each User "<Name>" 
	
	Examples: 
		|Name|Job|
		|Sandhya|QA|
		|Navya|SrQA|
		|Sunayna|QALead| 
		
