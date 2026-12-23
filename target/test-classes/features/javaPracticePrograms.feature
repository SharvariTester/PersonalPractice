Feature: Application Login


Scenario: Admin login

Given User checks basic java program
# Below program is to print number pyramids
When user creates "<upOrdown>" pyramid with numbers with line delimeter "<delimeter>" and maxCount "<maxCount>"

Examples:
| upOrdown | delimeter | maxCount |
| up       | 6         | 21       |
| down     | 7         | 28       |


