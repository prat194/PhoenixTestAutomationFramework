package com.api.tests;

import org.testng.annotations.Test;

import com.api.constants.Role;
import com.api.pojo.CreateJobPayload;
import com.api.pojo.Customer;
import com.api.pojo.CustomerAddress;
import com.api.pojo.CustomerProduct;
import com.api.pojo.Problems;
import com.api.utils.AuthTokenProvider;
import com.api.utils.ConfigManager;
import com.api.utils.SpecUtil;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class CreateJobAPITest {

		

		@Test
		public void createJobAPITest()
		{
			Customer customer=new Customer("prateek", "jain", "1231231234", "", "prat123@gmail.com", "");
			CustomerAddress customerAddress=new CustomerAddress("f 23", "Test1", "Test2", "Test3", "Test4", "324008", "india", "rajasthan");
	 		CustomerProduct customerProduct=new CustomerProduct("2025-10-05T18:30:00.000Z", "18800134162993", "18800134162993", "18800134162993", "2025-10-05T18:30:00.000Z", 1, 1);
			Problems problems=new Problems(1, "Battery Issue");
			Problems[] problemsArray = new Problems[1];
			problemsArray[0] =problems;
	 		
			CreateJobPayload createJobPayload=new CreateJobPayload(0, 2, 1, 1, customer, customerAddress, customerProduct, problemsArray);
			given()
				.spec(SpecUtil.reuqestSpecWithAuth(Role.FD, createJobPayload))
				.log().all()
				.when()
					.post("/job/create")
				.then()
					.spec(SpecUtil.responseSpec_JSON(200));
					
				
		}
}
