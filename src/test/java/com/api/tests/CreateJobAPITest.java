package com.api.tests;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.startsWith;
import java.util.ArrayList;
import java.util.List;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import com.api.constants.Model;
import com.api.constants.OEM;
import com.api.constants.Platform;
import com.api.constants.Problem;
import com.api.constants.Product;
import com.api.constants.Role;
import com.api.constants.ServiceLocation;
import com.api.constants.Warrant_Status;
import com.api.request.model.CreateJobPayload;
import com.api.request.model.Customer;
import com.api.request.model.CustomerAddress;
import com.api.request.model.CustomerProduct;
import com.api.request.model.Problems;
import static com.api.utils.DateTimeUtil.*;
import static com.api.utils.SpecUtil.*;
import static io.restassured.module.jsv.JsonSchemaValidator.*;

public class CreateJobAPITest {

	private CreateJobPayload createJobPayload;
	
	@BeforeMethod(description = "Creating createjob api request payload")
	public void setup()
	{
		Customer customer = new Customer("prateek", "jain", "1231231234", "", "prat123@gmail.com", "");
		CustomerAddress customerAddress = new CustomerAddress("f 23", "Test1", "Test2", "Test3", "Test4", "324008",
				"india", "rajasthan");
		CustomerProduct customerProduct = new CustomerProduct(getTimeWithDaysAgo(10), "08800134162973",
				"08800134162973", "08800134162973", getTimeWithDaysAgo(10), Product.NEXUS_2.getCode(), Model.NEXUS_2_BLUE.getCode());
		Problems problems = new Problems(Problem.SMARTPHONE_IS_RUNNING_SLOW.getCode(), "Battery Issue");
		List<Problems> problemList = new ArrayList<Problems>();
		problemList.add(problems);

		createJobPayload = new CreateJobPayload(ServiceLocation.SERVICE_LOCATION_A.getCode(), Platform.FRONT_DESk.getCode(), Warrant_Status.INT_WARRANTY.getCode(), OEM.GOOGLE.getCode(), customer, customerAddress, customerProduct,
				problemList);

	}
	@Test(description = "Verify if create job API is able to create Inwarranty Job", groups = {"api","smoke","regression"})
	public void createJobAPITest() {
				given()
					.spec(reuqestSpecWithAuth(Role.FD, createJobPayload))
					.log().all()
				.when()
					.post("/job/create")
				.then()
					.spec(responseSpec_JSON(200))
					.body(matchesJsonSchemaInClasspath("response-schema/CreateJobAPIResponseSchema.json"))
					.body("message", equalTo("Job created successfully. ")).body("data.mst_service_location_id", equalTo(1))
					.body("data.job_number", startsWith("JOB_"));

	}
}
