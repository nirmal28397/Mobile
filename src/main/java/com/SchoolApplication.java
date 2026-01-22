
package com;

import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SchoolApplication {
	static Logger l=Logger.getLogger(SchoolApplication.class);
	public static void main(String[] args) {
		PropertyConfigurator.configure("log4j.properties");
	    l.info("Started");
		SpringApplication.run(SchoolApplication.class, args);
		l.warn("Ended");
	
		
	} 

}
