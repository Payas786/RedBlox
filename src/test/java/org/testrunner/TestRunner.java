package org.testrunner;

import org.junit.runner.RunWith;

import cucumber.api.CucumberOptions;
import cucumber.api.junit.Cucumber;

@RunWith(Cucumber.class)
@CucumberOptions(features = "C:\\Users\\Syed Irfan\\eclipse-workspace\\Redblox\\src\\test\\resources\\LoginPage.feature",
				glue = "org.stepdefinition")

public class TestRunner {

}
