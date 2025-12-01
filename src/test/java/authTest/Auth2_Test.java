package authTest;

import static io.restassured.RestAssured.*;
import org.testng.annotations.Test;

import io.restassured.response.Response;

public class Auth2_Test {
@Test
public void atest()
{
	//API1 get auth
		Response res= given()
		.formParam("client_id", "ninza-client")
		.formParam("client_secret", "gPQBf1Yxew5OMccMhzos1GefIyiSnXzM")
		.formParam("grant_type", "client_credentials")
		.when()
		.post("http://49.249.28.218:8180/auth/realms/ninza/protocol/openid-connect/token");
		res.then().log().all();
		System.out.println("Form Param");
		//capture the token from response
		String token=res.jsonPath().get("access_token");
		
		//API2 get Payroll
	given().auth().oauth2(token) //to get projects we want token that got from API1
	.get("http://49.249.28.218:8091/projects-paginated")
	.then()
	.log().all();
}

}
