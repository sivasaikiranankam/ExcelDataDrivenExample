Feature: Excel-driven login tests
  Scenario Outline: Verify login using credentials stored in Excel
    Given I open the SauceDemo login page
    When I login using Excel row <excelRow>
    Then the login result should be "<expectedResult>"
    Examples:
      | excelRow | expectedResult |
      | 2        | Success        |
      | 3        | Failure        |
