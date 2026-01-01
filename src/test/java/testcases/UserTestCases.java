package testcases;
import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.notNullValue;

import java.util.ArrayList;
import java.util.List;

import org.testng.annotations.Test;
import io.restassured.http.ContentType;
import payloads.Payloads;

import pojo.User1;
import routes.Routes;

public class UserTestCases extends BaseClass{

	String uname;
	String fname;
	int uid;
	String incorrectuser = "dfdf";
			
	//Create New User
	@Test
	public void testCreateNewUser() {
		User1 newuserpayload = Payloads.UserPayload1();
		uname =newuserpayload.getUsername();
		fname = newuserpayload.getFirstName();
		uid = newuserpayload.getId();
		given()
			.contentType(ContentType.JSON)
			.body(newuserpayload)
		.when()
			.post(Routes.CREATE_USER)
		.then()
			.log().body()
			.statusCode(200)
			.body("message", notNullValue())
			.body("message", equalTo(String.valueOf(uid)));
	}

	//Get user by Name
	@Test(dependsOnMethods= {"testCreateNewUser"})
	public void testGetUserByName() {
		given()
			.pathParam("username", uname)
		.when()
			.get(Routes.GET_USER_BY_NAME)
		.then()
			.statusCode(200)
			.log().body()
			.contentType(ContentType.JSON)
			.body("size()", greaterThan(0))
			.body("id", equalTo(uid))
			.body("username", equalTo(uname))
			.body("firstName", equalTo(fname))
			.assertThat().body(matchesJsonSchemaInClasspath("getuserschema.json"));;
	}


	// Update User By Name
	@Test (dependsOnMethods= {"testGetUserByName"})
	public void testUpdateUser() {
		User1 newuserpayload = Payloads.UserPayload1();

		given()
			.contentType(ContentType.JSON)
			.pathParam("username", uname)
			.body(newuserpayload)
		.when()
			.put(Routes.UPDATE_USER_BY_NAME)
		.then()
			.log().all()
			.statusCode(200);
		
		uname = newuserpayload.getUsername();
		uid = newuserpayload.getId();
		
		//Verify Update
		given()
			.pathParam("username", uname)
		.when()
			.get(Routes.GET_USER_BY_NAME)
		.then()
			.statusCode(200)
			.log().body()
			.contentType(ContentType.JSON)
			.body("size()", greaterThan(0))
			.body("id", equalTo(uid))
			.body("username", equalTo(uname));
	}

	//Get user by Name
	//@Test(dependsOnMethods= {"testUpdateUser"})
	public void testGetUserByNameAgain() {
		given()
			.pathParam("username", uname)
		.when()
			.get(Routes.GET_USER_BY_NAME)
		.then()
			.statusCode(200)
			.log().body()
			.contentType(ContentType.JSON)
			.body("size()", greaterThan(0))
			.body("id", equalTo(uid))
			.body("username", equalTo(uname));

		//to compare ids use long
	}
	
	//Delete User By Name
	@Test (dependsOnMethods= {"testUpdateUser"})
	public void testDeleteUser() {
		given()
			.pathParam("username", uname)
		.when()
			.delete(Routes.DELETE_USER_BY_NAME)
		.then()
			.statusCode(200)
			.body("message", equalTo(uname));
		
		//verify delete
		given()
			.pathParam("username", uname)
        .when()
        	.get(Routes.GET_USER_BY_NAME)
        .then()
        	.statusCode(404)
        	.body("message", equalTo("User not found"));

	}
	
	//Get user by Incorrect Name
	@Test(dependsOnMethods= {"testDeleteUser"})
	public void testGetUserByIncorrectName() {
		incorrectuser = configReader.getProperty("incorrectusername");
		given()
			.pathParam("username", incorrectuser)
		.when()
			.get(Routes.GET_USER_BY_INCORRECTNAME)
		.then()
			.statusCode(404)
			.log().body()
			.contentType(ContentType.JSON)
			.body("size()", greaterThan(0));

	}
		
	//Get user by Incorrect Name
	@Test(dependsOnMethods= {"testGetUserByIncorrectName"})
	public void testDeleteUserByIncorrectName() {

		given()
			.pathParam("username", incorrectuser)
		.when()
			.get(Routes.DELETE_USER_BY_INCORRECTNAME)
		.then()
			.statusCode(404)
			.log().body()
			.contentType(ContentType.JSON)
			.body("size()", greaterThan(0));
	}
		
	//Create with List
	@Test()
	public void testCreateUserWithList() {
		List<User1> newlistuserpayload = Payloads.UserListPayload();
		given()
			.contentType("application/json")
			.body(newlistuserpayload)
		.when()
			.post("/user/createWithList")
		.then()
			.statusCode(200)
			.log().body()
			.body("message", notNullValue())
			.body("type", equalTo("unknown"))
			.body("size()", equalTo(3));
	}

	//Create with Array
	@Test()
	public void testCreateUserWithArray() {

		User1[] users = Payloads.UserArrayPayload();
		given()
			.contentType("application/json")
			.body(users)
		.when()
			.post("/user/createWithArray")
		.then()
			.log().body()
			.statusCode(200)
			.body("code", equalTo(200))
			.body("message", notNullValue())
			.body("size()", equalTo(3));

		//Verify Array has been Added
		given()
			.pathParam("username", users[0].getUsername())
		.when()
			.get(Routes.GET_USER_BY_NAME)
		.then()
			.statusCode(200)
			.body("username", equalTo(users[0].getUsername()))
			.body("email", equalTo(users[0].getEmail()))
			.body("firstName", equalTo(users[0].getFirstName()))
			.body("lastName", equalTo(users[0].getLastName()));
	}

}
