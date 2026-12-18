package com.api.tests;

import org.testng.annotations.Test;
import static com.api.utils.SpecUtil.*;
import static com.api.constants.Role.*;
import static io.restassured.RestAssured.*;
import java.io.IOException;
import static io.restassured.module.jsv.JsonSchemaValidator.*;

public class UserDetailsAPITest {

		@Test(description = "Verify if user details API response is shown correctly", groups = {"api","smoke","regression"})
		public void userDetailsAPITest() throws IOException
		{
			
			given()
				.spec(reuqestSpecWithAuth(FD))
			.when()
				.get("userdetails")
			.then()
				.spec(responseSpec())
				.and()
				.body(matchesJsonSchemaInClasspath("response-schema/UserDetailsResponseSchema.json"));				
		}
}