Feature: Application Login


Scenario: Java Programs 

Given User checks basic java program
# Below program is to print number pyramids
When user creates "<upOrdown>" pyramid with numbers with line delimeter "<delimeter>" and maxCount "<maxCount>"
#cretae diamond printing program, hollow square printing program
And User finds "<minimumOrmaximum>" value from given matix
And User finds a minimum number in matrix and the maximum number in a column of this value

Examples:
| upOrdown | delimeter | maxCount | minimumOrmaximum |
| up       | 6         | 21       | minimum          |
| down     | 7         | 28       | maximum          |


