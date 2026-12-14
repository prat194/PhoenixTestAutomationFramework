package com.api.tests;

import org.testng.annotations.Test;
import com.api.utils.SpecUtil;
import static com.api.constants.Role.*;
import static io.restassured.RestAssured.*;
import java.io.IOException;
import io.restassured.module.jsv.JsonSchemaValidator;

public class UserDetailsAPITest {

		@Test
		public void userDetailsAPITest() throws IOException
		{
			
			given()
				.spec(SpecUtil.reuqestSpecWithAuth(FD))
			.when()
				.get("userdetails")
			.then()
				.spec(SpecUtil.responseSpec())
				.and()
				.body(JsonSchemaValidator.matchesJsonSchemaInClasspath("response-schema/UserDetailsResponseSchema.json"));				
		}
}