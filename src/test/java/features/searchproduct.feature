Feature: search and place the order for products
  @offerpage
  Scenario Outline: Search Experience for product search both home and offers page
    Given user is on greenkart landing page
    When user searched with shortname <name> and extracted actual name of the product
    Then user searched for  <name> shortname in offer page
    And validate product name in offers page matches with landing page
    Examples:
    |name|
    |Tom|
    |Beet|
