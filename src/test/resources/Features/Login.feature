Feature: Login test

  #Background: Application is up and running

  @xyz
    Scenario: Valid_Login_TC001
      Given user is in login page
      When user enter valid credentials userid  and password and  hit login button
      Then user should navigated to home page
    #  And user should be able to logout button on home page



@abc
  Scenario Outline: Valid_Login_TC001
    Given user is in login page
    When user enter valid credentials userid as "<username>" and password as "<password>" and  hit login button
    Then user should navigated to home page
    #  And user should be able to logout button on home page

    Examples:
      |username|password|
      |admin|admin|
      |admin2|pwd2|