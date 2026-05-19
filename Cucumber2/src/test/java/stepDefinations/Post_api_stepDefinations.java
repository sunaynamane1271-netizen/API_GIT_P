package stepDefinations;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import org.testng.Assert;
import Api_Trigger.Common;
import Api_Trigger.Req_pojo;
import Api_Trigger.utility;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import pojo_class.res_pojo;
import tools.jackson.databind.ObjectMapper;

public class Post_api_stepDefinations {

	File log_dir;
	String requestbody;
	String hostname;
	String resource;
	String endpoint;
	Response response;
	int statusCode;

	@Given("Enter NAME and JOB in request body")
	public void enter_name_and_job_in_request_body() {
		log_dir = utility.createFolder("PostAPI");
		Req_pojo objpojo = new Req_pojo();
		ObjectMapper objMap = new ObjectMapper();
		objpojo.setName("Sunayna");
		objpojo.setJob("QA Lead");
		requestbody = objMap.writeValueAsString(objpojo);
		System.out.println(requestbody);
		hostname = "https://reqres.in/";
		resource = "api/users";
		endpoint = hostname + resource;
	}

	@Given("Enter {string} and {string} in request body")
	public void enter_and_in_request_body(String req_name, String req_job) {
		log_dir = utility.createFolder("PostAPIDataDriven");
		Req_pojo objpojo = new Req_pojo();
		ObjectMapper objMap = new ObjectMapper();
		objpojo.setName(req_name);
		objpojo.setJob(req_job);
		requestbody = objMap.writeValueAsString(objpojo);
		System.out.println(requestbody);
		hostname = "https://reqres.in/";
		resource = "api/users";
		endpoint = hostname + resource;
	}

	@When("Sent the request payload to endpoint")
	public void sent_the_request_payload_to_endpoint() {
		response = Common.Trigger_Post_Api(endpoint, requestbody);
	}

	@Then("Validate Statuscode")
	public void validate_statuscode() {
		statusCode = response.getStatusCode();
		System.out.println(statusCode);
	}

	@Then("Validate responsebody parameters")
	public void validate_responsebody_parameters() {
		res_pojo responsebody = response.as(res_pojo.class);
		System.out.println(response.getBody().asString());

		JsonPath jsnph = new JsonPath(requestbody);
		String req_name = jsnph.getString("name");
		String req_job = jsnph.getString("job");
		LocalDateTime curTime = LocalDateTime.now();
		String expDate = curTime.toString().substring(0, 11);

		String res_name = responsebody.getName();
		String res_job = responsebody.getJob();
		String res_id = responsebody.getId();
		String res_createdAt = responsebody.getCreatedAt().substring(0, 11);
		String res_meta_powered_by = responsebody.get_meta().getPowered_by();
		String res_meta_docs_url = responsebody.get_meta().getDocs_url();
		String res_meta_upgrade_url = responsebody.get_meta().getUpgrade_url();
		String res_meta_example_url = responsebody.get_meta().getExample_url();
		String res_meta_variant = responsebody.get_meta().getVariant();

		Assert.assertEquals(req_name, res_name, "name key is not expected");
		Assert.assertEquals(req_job, res_job, "job key is not expected");
		Assert.assertEquals(expDate, res_createdAt, "time/date key is not expected");
		Assert.assertEquals(res_meta_powered_by, "ReqRes", "Powered_by key is not valid");
		Assert.assertNotNull(res_id, "id is less than 1");

	}

	@Then("Create the Log File")
	public void create_the_log_file() throws IOException {
		utility.createLogFile("post_R_A", log_dir, statusCode, endpoint, response.getHeaders().toString(),
				response.getBody().asString());
	}

	@Then("Create the Log File for each User {string}")
	public void create_the_log_file_for_each_user(String req_name) throws IOException {
		utility.createLogFile("post_R_A_" + req_name, log_dir, statusCode, endpoint, response.getHeaders().toString(),
				response.getBody().asString());
	}
}
