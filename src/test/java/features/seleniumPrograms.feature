Feature: Selenium scripts for operations on Webpage

Scenario: Comparing searched names on different pages

Given User land on Greenkart landing page
When User search with "<shortName>" and extracts actual name of product
And User clicks on Offers page link
And User navigates to "<parentOrChild>" window
And User searches for the same "<shortName>"
#And User searched for same "<shortName>" in offers page to check if product exists
Then User compares displayed names on both pages
Examples:
| shortName | parentOrChild |
| tom       | child         |
## need to optimize xpath for child window method
