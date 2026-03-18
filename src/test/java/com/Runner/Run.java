package com.Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
//	features="Features",
		features="FlipkartSearchMultiData",
	glue="com.StepDefinition",
	dryRun=false,
	plugin="html:./CucumberReports/cucumberReports.html",
	tags="@multi"
	
			)
public class Run extends AbstractTestNGCucumberTests{

}
