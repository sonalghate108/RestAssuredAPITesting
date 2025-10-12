package testcases;

import static io.restassured.RestAssured.given;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.notNullValue;

import java.util.List;

import org.testng.ITestContext;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import payloads.Payloads;
import pojo.User;
import routes.Routes;
public class UserTest extends BaseClass{
	
	//get All users
	@Test
	public void testGetAllUsers() {
		
		given()
		
		.when()
			.get(Routes.GET_ALL_USERS)
		
		.then()
			.statusCode(200)
			.log().body()
			.contentType(ContentType.JSON)
			.body("size()", greaterThan(0));
	}
	
	//Get user by Id
	@Test
	public void testGetUserById() {
		
		int uid = configReader.getIntProperty("userId");
		given()
			.pathParam("id",uid )
		.when()
			.get(Routes.GET_USER_BY_ID)
		.then()
			.log().body()
			.statusCode(200);
	}
	
	//Get limited users
	@Test
	public void testGetLimitedUsers() {
		
		given()
			.pathParam("limit", 2)
		.when()
			.get(Routes.GET_USERS_WITH_LIMIT)
		.then()
			.log().all()
			.statusCode(200)
			.body("size()",equalTo(2));
	}
	
	@Test
	public void testCreateNewUser() {
		User newuserpayload = Payloads.UserPayload();
		
		int userid = given()
			.contentType(ContentType.JSON)
			.body(newuserpayload)
		.when()
			.post(Routes.CREATE_USER)
		.then()
			.log().body()
			.statusCode(201)
			.body("id", notNullValue())
			.extract().jsonPath().getInt("id");
		
		System.out.println(userid);
	}
	
	@Test
	
	public void testUpdateUser() {
		
		int userid = configReader.getIntProperty("userId");
		User updateuserpayload = Payloads.UserPayload();
		
		given()
			.contentType(ContentType.JSON)
			.pathParam("id", userid)
			.body(updateuserpayload)
		
		.when()
			.put(Routes.UPDATE_USER)
		.then()
			.log().all()
			.statusCode(200)
			.body("username", equalTo(updateuserpayload.getUsername()));
		
	}
	
	//Delete User
	
	@Test
	public void testDeleteUser() {
		int userid = configReader.getIntProperty("userId");
		
		given()
			.pathParam("id", userid)
		.when()
			.delete(Routes.DELETE_USER)
		
		.then()
			.statusCode(200);
	}

}
