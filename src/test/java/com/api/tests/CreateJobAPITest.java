package com.api.tests;

import static org.hamcrest.Matchers.*;

import java.util.ArrayList;
import java.util.List;

import org.testng.annotations.Test;

import com.api.constants.Role;
import com.api.request.model.CreateJobPayload;
import com.api.request.model.Customer;
import com.api.request.model.CustomerAddress;
import com.api.request.model.CustomerProduct;
import com.api.request.model.Problems;
import com.api.utils.AuthTokenProvider;
import com.api.utils.ConfigManager;
import com.api.utils.SpecUtil;

import io.restassured.http.ContentType;
import io.restassured.module.jsv.JsonSchemaValidator;

import static io.restassured.RestAssured.*;

public class CreateJobAPITest {

		

		@Test
		public void createJobAPITest()
		{
			Customer customer=new Customer("prateek", "jain", "1231231234", "", "prat123@gmail.com", "");
			CustomerAddress customerAddress=new CustomerAddress("f 23", "Test1", "Test2", "Test3", "Test4", "324008", "india", "rajasthan");
	 		CustomerProduct customerProduct=new CustomerProduct("2025-10-05T18:30:00.000Z", "38800134162973", "38800134162973", "38800134162973", "2025-10-05T18:30:00.000Z", 1, 1);
			Problems problems=new Problems(1, "Battery Issue");
			List<Problems> problemList = new ArrayList<Problems>();
			problemList.add(problems);
	 		
			CreateJobPayload createJobPayload=new CreateJobPayload(0, 2, 1, 1, customer, customerAddress, customerProduct, problemList);
			given()
				.spec(SpecUtil.reuqestSpecWithAuth(Role.FD, createJobPayload))
				.log().all()
				.when()
					.post("/job/create")
				.then()
					.spec(SpecUtil.responseSpec_JSON(200))
					.body(JsonSchemaValidator.matchesJsonSchemaInClasspath("response-schema/CreateJobAPIResponseSchema.json"))
					.body("message", equalTo("Job created successfully. "))
					.body("data.mst_service_location_id",equalTo(1))
					.body("data.job_number",startsWith("JOB_"));
					
				
		}
}
