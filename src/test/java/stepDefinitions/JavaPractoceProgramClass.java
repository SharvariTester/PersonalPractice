package stepDefinitions;

import java.lang.classfile.instruction.SwitchCase;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class JavaPractoceProgramClass {

	@Given("User checks basic java program")
	public void user_checks_basic_java_program() {
	    System.out.println("Inside Java programs");
	}
	
	@When("user creates {string} pyramid with numbers")
	public void user_creates_pyramid_with_numbers(String upOrDown) {
		
		int lineDelimiter = 4;
		
		switch(upOrDown){
			
			case "up":
				
			for (int i=10; i>0; i--) {
				
				for (int j=0; (lineDelimiter-j>0);j++ ) {
					
					System.out.print(" "+i);
					if (j==(lineDelimiter-1))
						break;
					i--;
				}
				System.out.println("");
				lineDelimiter--;
							
			}
				
				break;
				
				
			case "down" :	
				
				for (int i=1; i<11; i++) {
					  
					  for (int j = lineDelimiter; j>0; j--) {
						  System.out.print(" "+i);
						  if (j==1)
							  break;
						  i++;
					  }
						
					  System.out.println();
					  lineDelimiter--;
					  
				  }
				break;
		}
	  
	}
	
	@When("user creates inverted pyramid with numbers")
	public void user_creates_inverted_pyramid_with_numbers() {
		int lineDelimiter = 4;
	  for (int i=1; i<11; i++) {
		  
		  for (int j = lineDelimiter; j>0; j--) {
			  System.out.print(" "+i);
			  if (j==1)
				  break;
			  i++;
		  }
			/*
			 * for (int j=9; j>0; j--) { System.out.print(" "+(i-j)); }
			 */
		  System.out.println();
		  lineDelimiter--;
		  
	  }
	}
	
	
	
}
