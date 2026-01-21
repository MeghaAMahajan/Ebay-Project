Feature: Search Product

  As a customer
  I want to search for products
  So that I can find items I want to buy

  Scenario: User searches for a valid product
    Given user is on the home page
    When user searches for product "Laptop"
    Then search results should display products related to "Laptop"
