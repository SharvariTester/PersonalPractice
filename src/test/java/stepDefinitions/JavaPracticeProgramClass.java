package stepDefinitions;

import java.lang.classfile.instruction.SwitchCase;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class JavaPracticeProgramClass {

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
	
	
	
	
	
}
