package stepDefinitions;

import java.lang.classfile.instruction.SwitchCase;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class JavaPracticeProgramClass {

	@Given("User checks basic java program")
	public void user_checks_basic_java_program() {
		System.out.println("Inside Java programs");
	}

	@When("user creates {string} pyramid with numbers")
	public void user_creates_pyramid_with_numbers(String upOrDown) {

		int lineDelimiter = 4, maxNoToPrint = 10;

		switch (upOrDown) {

		case "up":

			for (int i = maxNoToPrint; i > 0; i--) {

				for (int j = 0; (lineDelimiter - j > 0); j++) {

					System.out.print(" " + i);
					if (j == (lineDelimiter - 1))
						break;
					i--;
				}
				System.out.println("");
				lineDelimiter--;

			}

			break;

		case "down":

			for (int i = 1; i < (maxNoToPrint + 1); i++) {

				for (int j = lineDelimiter; j > 0; j--) {
					System.out.print(" " + i);
					if (j == 1)
						break;
					i++;
				}

				System.out.println();
				lineDelimiter--;

			}
			break;
		}

	}

	/*
	 * @When("user creates inverted pyramid with numbers") public void
	 * user_creates_inverted_pyramid_with_numbers() { int lineDelimiter = 4; for
	 * (int i=1; i<11; i++) {
	 * 
	 * for (int j = lineDelimiter; j>0; j--) { System.out.print(" "+i); if (j==1)
	 * break; i++; }
	 * 
	 * for (int j=9; j>0; j--) { System.out.print(" "+(i-j)); }
	 * 
	 * System.out.println(); lineDelimiter--;
	 * 
	 * } }
	 */

	/*
	 * @When("user creates {string} pyramid with numbers with line delimeter {string} and maxCount {string}"
	 * ) public void
	 * user_creates_pyramid_with_numbers_with_line_delimeter_and_max_count(String
	 * upOrDown, String delimiter, String maxCount) { // int lineDelimiter = 4,
	 * maxNoToPrint = 10; int lineDelimiter = Integer.valueOf(delimiter),
	 * maxNoToPrint = Integer.valueOf(maxCount); int limiter = lineDelimiter; switch
	 * (upOrDown) {
	 * 
	 * case "up": System.out.println("I am in Up");
	 * 
	 * 
	 * for (int i = maxNoToPrint; i > 0; i--) {
	 * 
	 * for (int j = 0; (lineDelimiter - j > 0); j++) {
	 * 
	 * System.out.print(" " + i); if (j == (lineDelimiter - 1)) break; i--; }
	 * System.out.println(""); lineDelimiter--;
	 * 
	 * }
	 * 
	 * break;
	 * 
	 * 
	 * for (int i = 1; i <= maxNoToPrint; i++) { for (int j = 0; j <= lineDelimiter;
	 * j++) { System.out.print(" " + i); i++; if ((limiter - j) == lineDelimiter) {
	 * System.out.println(); i--; break; } }
	 * 
	 * lineDelimiter--;
	 * 
	 * }
	 * 
	 * break;
	 * 
	 * case "down":
	 * 
	 * System.out.println("I am in Down"); for (int i = 1; i < (maxNoToPrint + 1);
	 * i++) {
	 * 
	 * for (int j = lineDelimiter; j > 0; j--) { System.out.print(" " + i); if (j ==
	 * 1) break; i++; }
	 * 
	 * System.out.println(); lineDelimiter--;
	 * 
	 * } break; }
	 * 
	 * }
	 */

	// Need to include below logic
	/*
	 * @When("user creates {string} pyramid with numbers") public void
	 * user_creates_pyramid_with_numbers(String upOrDown) {
	 * 
	 * int lineDelimiter = 4;
	 * 
	 * switch(upOrDown){
	 * 
	 * case "up":
	 * 
	 * for (int i=10; i>0; i--) {
	 * 
	 * for (int j=0; (lineDelimiter-j>0);j++ ) {
	 * 
	 * System.out.print(" "+i); if (j==(lineDelimiter-1)) break; i--; }
	 * System.out.println(""); lineDelimiter--;
	 * 
	 * }
	 * 
	 * break;
	 * 
	 * 
	 * case "down" :
	 * 
	 * for (int i=1; i<11; i++) {
	 * 
	 * for (int j = lineDelimiter; j>0; j--) { System.out.print(" "+i); if (j==1)
	 * break; i++; }
	 * 
	 * System.out.println(); lineDelimiter--;
	 * 
	 * } break; }
	 * 
	 * }
	 * 
	 * @When("user creates inverted pyramid with numbers") public void
	 * user_creates_inverted_pyramid_with_numbers() { int lineDelimiter = 4; for
	 * (int i=1; i<11; i++) {
	 * 
	 * for (int j = lineDelimiter; j>0; j--) { System.out.print(" "+i); if (j==1)
	 * break; i++; }
	 * 
	 * for (int j=9; j>0; j--) { System.out.print(" "+(i-j)); }
	 * 
	 * System.out.println(); lineDelimiter--;
	 * 
	 * } }
	 * 
	 */

	@When("user creates {string} pyramid with numbers with line delimeter {string} and maxCount {string}")
	public void user_creates_pyramid_with_numbers_with_line_delimeter_and_max_count(String string, String string2, String string3) {
	   System.out.println("inside method");
	   
	   int lineDelimiter = 4, lineDelimiter1 = 4;
		 
	
		  for (int i=10; i>0; i--) {
		 
		 for (int j=0; (lineDelimiter-j>0);j++ ) {
		 
		  System.out.print(" "+i); if (j==(lineDelimiter-1)) break; i--; }
		  System.out.println(""); lineDelimiter--;
		  
		  }
		  
		 System.out.println();
		  
			/*
			 * for (int i=1; i<11; i++) {
			 * 
			 * for (int j = lineDelimiter1; j>0; j--) { System.out.print(" "+i); if (j==1)
			 * break; i++; }
			 * 
			 * System.out.println(); lineDelimiter1--;
			 * 
			 * }
			 */
		 int breakLine = 3;
		 for (int i=1; i<11; i++) {
			  
			  for (int j = 1; j<=lineDelimiter1; j++) {
				  System.out.print(" "+i);
				  if (j+breakLine == lineDelimiter1)
			  break; 
				  i++; 
				  }
			  breakLine--;
			  
			  System.out.println(); 			  
			  }
		  
		  
	}

}
