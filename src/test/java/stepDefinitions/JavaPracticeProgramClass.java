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
}
