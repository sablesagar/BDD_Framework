Feature: Flipkart Login Functionality

  Scenario Outline: Successful login with valid credentials
  Given User should on Test Login
  When User Entered "<username>" and "<password>"
  Then user Click on submit button and validate title
    
    
    Examples:
    
      | username           | password      |
      |  student           | Password123    |
      	