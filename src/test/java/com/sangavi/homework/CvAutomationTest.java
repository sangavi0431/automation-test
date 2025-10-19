package com.sangavi.homework;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import static org.assertj.core.api.Assertions.assertThat;


public class CvAutomationTest {
	
	private MyCv myCv;
	
	@BeforeTest
	public void setupCv() {
		myCv=new MyCv("Sangavi Sankaran",21,"Bangalore","sangavisankar31@gmail.com","Fresher QA");
		
		System.out.println("--- CV Data Initialization (@BeforeTest) Complete ---");
			}
	@Test
    public void printCvDetails() {
        System.out.println("\nConsole Outcome (Beautified Print):");

        System.out.println(myCv.toString()); 
    }
	
	@AfterTest 
    public void validateRequiredFields() {
        System.out.println("\n--- Starting Field Validation (@AfterTest) with AssertJ ---");
        
       
        assertThat(myCv).as("CV object should not be null").isNotNull();
        
        
        assertThat(myCv.getName()).as("Name field must be present").isNotEmpty();
        assertThat(myCv.getAddress()).as("Address field must be present").isNotEmpty();
        assertThat(myCv.getEmail()).as("Email field must be present").isNotEmpty();
        assertThat(myCv.getJobTitle()).as("Job Title field must be present").isNotEmpty();
        
        
        assertThat(myCv.getAge()).as("Age field must be greater than 0").isGreaterThan(0);
                
        System.out.println("--- All Required Fields Validated Successfully ---");
    }
	
}

