package Api_Trigger;
import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;
import io.restassured.response.Response;
public class Common {
	
	static String headername1 = "Content-Type";
	static String headervalue1 = "application/json";
	static String headername2 = "x-api-key";
	static String headervalue2 = "reqres_2fd3dde8996c4ddf99507b3dbe3fcaa0";

	public static Response Trigger_Post_Api(String endpoint,String requestbody) {
		RequestSpecification req_sp= RestAssured.given();
		req_sp.header(headername1,headervalue1);
		req_sp.header(headername2,headervalue2);
		req_sp.body(requestbody);
		Response response= req_sp.post(endpoint);
		return response;
	}
	
	public static Response Trigger_Put_Api(String endpoint,String requestbody) {
		RequestSpecification req_sp = RestAssured.given();
		req_sp.header(headername1,headervalue1 );
		req_sp.header(headername2,headervalue2 );
		req_sp.body(requestbody);
		Response response =req_sp.put(endpoint);
		return response;
	}
	
	public static Response Trigger_get_Api(String endpoint) {
		RequestSpecification req_sp= RestAssured.given();
		req_sp.header(headername2,headervalue2);
		Response response=req_sp.get(endpoint);
		return response;
	}

}
