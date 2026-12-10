package com.api.tests;

import org.testng.annotations.Test;
import static com.api.constants.Role.*;
import static com.api.utils.AuthTokenProvider.*;
import static com.api.utils.ConfigManager.*;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
import java.io.IOException;
import io.restassured.http.ContentType;
import io.restassured.http.Header;
import io.restassured.module.jsv.JsonSchemaValidator;

public class UserDetailsAPITest {

		@Test
		public void userDetailsAPITest() throws IOException
		{
			Header header = new Header("Authorization", getToken(FD));
			given()
				.baseUri(getProperty("BASE_URI"))
				.and()
				.header(header)
				.and()
				.accept(ContentType.JSON)
			.when()
				.get("userdetails")
			.then()
				.statusCode(200)
				.log().all()
				.time(lessThan(1000L))
				.and()
				.body(JsonSchemaValidator.matchesJsonSchemaInClasspath("response-schema/UserDetailsResponseSchema.json"));				
		}
}