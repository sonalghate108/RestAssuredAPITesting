package testcases;
import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.notNullValue;
import java.util.Map;
import org.json.JSONObject;
import org.testng.annotations.Test;
import io.restassured.http.ContentType;
import pojo.User1;
import routes.Routes;


public class UserDataDrivenTestCases extends BaseClass{
	
	@Test(dataProvider="csvUserDataProvider",dataProviderClass=utilities.DataProviders.class)
	public void testAddNewUser(String id,String username, String firstName, String lastName,String email, String password,String phone,String userStatus) {
		JSONObject requestBody = new JSONObject();
		requestBody.put("id", Integer.parseInt(id));
		requestBody.put("username", username);
		requestBody.put("firstName", firstName);
		requestBody.put("lastName", lastName);
		requestBody.put("email", email);
		requestBody.put("password", password);
		requestBody.put("phone", phone);
		requestBody.put("userStatus", Integer.parseInt(userStatus));
		
	 	given()
			.contentType(ContentType.JSON)
			.body(requestBody.toString())
		.when()
			.post(Routes.CREATE_USER)
			.then()
			.log().body()
			.statusCode(200)
			.body("message", notNullValue())
			.body("message", equalTo(String.valueOf(id)));
		
		
	 	given()
			.contentType(ContentType.JSON)
			.pathParam("username", username)
		.when()
			.get(Routes.GET_USER_BY_NAME)

		.then()
			.statusCode(200)
			.log().body()
			.contentType(ContentType.JSON)
			.body("size()", greaterThan(0))
			.body("id", equalTo(Integer.parseInt(id)))
			.body("username", equalTo(username))
			.body("firstName", equalTo(firstName))
			.assertThat().body(matchesJsonSchemaInClasspath("getuserschema.json"));
	}
	

	@Test(dataProvider="jsonUserDataProvider",dataProviderClass=utilities.DataProviders.class)
	public void testAddNewProduct(Map<String,String> data) {
		
		String id = data.get("id");
		String username = data.get("username");
		String firstName = data.get("firstName");
		String lastName = data.get("lastName");
		String email = data.get("email");
		String password = data.get("password");
		String phone = data.get("phone");
		String userStatus = data.get("userStatus");
		
		User1 user = new User1(Integer.parseInt(id),username,firstName,lastName,email,password,phone,Integer.parseInt(userStatus));
		
		given()
			.contentType(ContentType.JSON)
			.body(user)
		.when()
			.post(Routes.CREATE_USER)
		.then()
			.log().body()
			.statusCode(200)
			.body("message", notNullValue())
			.body("message", equalTo(String.valueOf(id)));
		
		
		given()
			.contentType(ContentType.JSON)
			.pathParam("username", username)
		.when()
			.get(Routes.GET_USER_BY_NAME)
		.then()
			.statusCode(200)
			.log().body()
			.contentType(ContentType.JSON)
			.body("size()", greaterThan(0))
			.body("id", equalTo(Integer.parseInt(id)))
			.body("username", equalTo(username))
			.body("firstName", equalTo(firstName))
			.assertThat().body(matchesJsonSchemaInClasspath("getuserschema.json"));
	}
	
}