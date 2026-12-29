Feature: Selenium scripts for operations on Webpage


Scenario: Admin login

Given User land on Greenkart laning page
When User search with "<shortName>" and extracts actual name of product
Then User searched for same "<shortName>" in offers page to check if product exists
Examples:
| shortName |
| tom       |


