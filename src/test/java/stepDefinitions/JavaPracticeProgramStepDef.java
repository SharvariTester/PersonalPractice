package stepDefinitions;

import java.lang.classfile.instruction.SwitchCase;
import java.util.ArrayList;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class JavaPracticeProgramStepDef {

	@Given("User checks basic java program")
	public void user_checks_basic_java_program() {
		System.out.println("Inside Java programs");
	}

	@When("user creates {string} pyramid with numbers with line delimeter {string} and maxCount {string}")
	public void user_creates_pyramid_with_numbers_with_line_delimeter_and_max_count(String upOrdown, 
			String delimeter, String maxCount) {
	   System.out.println("inside method");
	   
	   int lineDelimiter = Integer.parseInt(delimeter),
			   intMaxCount = Integer.parseInt(maxCount) ;
			//   lineDelimiter1 = 4;
	   
	   
	   switch (upOrdown) {
	    case "up":
	        System.out.println("inside switch up");
	        int breakLine = lineDelimiter-1;
			 for (int i=1; i<(intMaxCount+1); i++) {
				  
				  for (int j = 1; j<=lineDelimiter; j++) {
					  System.out.print(" "+i);
					  if (j+breakLine == lineDelimiter)
				  break; 
					  i++; 
					  }
				  breakLine--;
				  
				  System.out.println(); 			  
				  }
			  
	        break;
	    case "down":
	        System.out.println("inside switch down");
			  for (int i=intMaxCount; i>0; i--) {
					 
					 for (int j=0; (lineDelimiter-j>0);j++ ) {
					 
					  System.out.print(" "+i); if (j==(lineDelimiter-1)) break; i--; }
					  System.out.println(""); lineDelimiter--;
					  
					  }
					  
					 System.out.println();
	        break;
	}
		  
	}
	
	@When("User finds {string} value from given matix")
	public void user_finds_value_from_given_matix(String minOrmax) {
		
		int[][] givenMatrix = {
			    {100, 20, 02, 640},
			    {40, 580, 01, 500},
			    {270, 80, 900, 10}
			}; 
		
		int minMax = givenMatrix[0][0];
		   switch (minOrmax) {
		    case "minimum":
		    	for (int i = 0; i < givenMatrix.length; i++) {
		    	    for (int j = 0; j < givenMatrix[i].length; j++) {
		    	        if (minMax > givenMatrix[i][j])
		    	        	minMax = givenMatrix[i][j];
		    	    }
		    	}
		    	
		    	System.out.println("The minimum value in a given matrix is: "+minMax);
				  
		        break;
		    case "maximum":
		       
		    	for (int i = 0; i < givenMatrix.length; i++) {
		    	    for (int j = 0; j < givenMatrix[i].length; j++) {
		    	        if (minMax < givenMatrix[i][j])
		    	        	minMax = givenMatrix[i][j];
		    	    }
		    	}
		    	
		    	System.out.println("The maximum value in a given matrix is: "+minMax);
		    	
		        break;
		  
		}
		
	}
	
	@When("User finds a minimum number in matrix and the maximum number in a column of this value")
	public void user_finds_a_minimum_number_in_matrix_and_the_maximum_number_in_a_column_of_this_value() {
	   
		int[][] givenMatrix = {
			    {100, 20, 02, 640},
			    {02, 580, 01, 500},
			    {270, 80, 900, 00}
			}; 
		
		int minMax = givenMatrix[0][0], colNo = 0;
		  
		    	for (int i = 0; i < givenMatrix.length; i++) {
		    		for (int j = 0; j < givenMatrix[i].length; j++) {
		    	        if (minMax > givenMatrix[i][j]) {
		    	        	minMax = givenMatrix[i][j];
		    	        	colNo = j;
		    	        }
		    	    }
		    	}
		    	
		    	System.out.println("The minimum value in a given matrix is: "+minMax+ " and column no is: "+colNo);
	
		    	int maxColNo = givenMatrix[0][colNo];
		    	for (int i = 0; i < givenMatrix.length; i++) {
		    		for (int j = 0; j < givenMatrix[i].length; j++) {
		    	        if (j==colNo &&  givenMatrix[i][colNo] > maxColNo) {
		    	        	maxColNo = givenMatrix[i][j];
		    	        }
		    			
		    	    }
		    	}
	System.out.println("Maximum value in a column of a lowest value row value in a matrix is: "+maxColNo);
	}
	
	
	@When("User sorts the array in {string} order")
	public void user_sorts_the_array_in_order(String ascendingOrdescending) {
		int arr[] = {12,14,1,5,9,15,3};
		 switch (ascendingOrdescending) {
	    case "ascending":
		for (int i=0; i< arr.length; i++) {
			
			for(int j=i+1; j< arr.length;j++) {
				
				if(arr[i] > arr[j]) {
					int receivedArr[] = swapIntegers(arr[i], arr[j]); 
					arr[i] = receivedArr[0];
					arr [j] = receivedArr[1];
				}
				
			}
			
		}
		
		System.out.println("printing swapped array for ascending: ");
		int asc = 0;
		while (asc<arr.length) {
			System.out.println(arr[asc]);
			asc++;
		}
		
		
		break;
		
		    case "descending":
		    	for (int i=0; i< arr.length; i++) {
					
					for(int j=i+1; j< arr.length;j++) {
						
						if(arr[j] > arr[i]) {
							int receivedArr[] = swapIntegers(arr[i], arr[j]); 
							arr[i] = receivedArr[0];
							arr [j] = receivedArr[1];
						}
						
					}
					
				}
				
				System.out.println("printing swapped array for descending: ");
				int dec = 0;
				while (dec<arr.length) {
					System.out.println(arr[dec]);
					dec++;
				}
		
		    	
		    	break;
	}
	}
	
	public static int[] swapIntegers (int a, int b) {
		int arrToSend[] = {b, a};
		return arrToSend;
	}
	
	@When("User reverses the string {string} and check if it is palindrome")
	public void user_reverses_the_string_and_check_if_it_is_palindrome(String stringToReverse) {
		/*
		 * String reversedString ; char a; for (int i=0; i<stringToReverse.length();
		 * i++) { a = stringToReverse.charAt(i);
		 * reversedString.charAt(stringToReverse.length()-i) = String.valueOf(a); }
		 */
		
		String reversedString = "";

		for (int i = stringToReverse.length() - 1; i >= 0; i--) {
		    char a = stringToReverse.charAt(i);
		    reversedString= reversedString+  a;
		}
		System.out.println("Reversed string is: "+reversedString);
		
		if (stringToReverse.equals(reversedString)) 
			System.out.println("The string is palindrome");
		else
			System.out.println("The string is not palindrome");
		
	}
	
	@When("user finds unique number in a list of array and to check which number appeared how many times")
	public void user_finds_unique_number_in_a_list_of_array_and_to_check_which_number_appeared_how_many_times() {
	   
		int[] givenArray = {3,4,2,2,3,6,7,8,8,8,7,6,6,3,10,7,7,5};
		ArrayList<Integer> listStorage = new ArrayList<Integer>();
		
		for (int i=0; i<givenArray.length; i++) {
			int k = 0;
			if(! listStorage.contains(givenArray[i])) {
			for (int j=1; j<givenArray.length; j++) {
				if(givenArray[i]==givenArray[j]) 
					k++;
				
			}
			
			if(k==1)
				System.out.println("In the given array, unique number is: "+givenArray[i]);
			
			System.out.println("The number : "+givenArray[i]+ " is repeased "+k+" times");
			listStorage.add(givenArray[i]);
			}
		}
	}
	
}
