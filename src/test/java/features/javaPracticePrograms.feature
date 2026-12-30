Feature: Application Login


Scenario: Java Programs 

Given User checks basic java program
# Below program is to print number pyramids
When user creates "<upOrdown>" pyramid with numbers with line delimeter "<delimeter>" and maxCount "<maxCount>"
#cretae diamond printing program, hollow square printing program
And User finds "<minimumOrmaximum>" value from given matix
And User finds a minimum number in matrix and the maximum number in a column of this value
And User sorts the array in "<ascendingOrdescending>" order
And User reverses the string "<stringToReverse>" and check if it is palindrome
And user finds unique number in a list of array and to check which number appeared how many times
## do java stream progs

Examples:
| upOrdown | delimeter | maxCount | minimumOrmaximum | ascendingOrdescending | stringToReverse |
| up       | 6         | 21       | minimum          | ascending             | read the paper  |
# | down     | 7         | 28       | maximum          | descending            | madam           |


