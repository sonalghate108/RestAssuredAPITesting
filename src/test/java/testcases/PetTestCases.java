package testcases;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.notNullValue;

import java.io.File;
import java.util.List;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import payloads.Payloads;
import pojo.Pet;
import routes.Routes;

public class PetTestCases extends BaseClass{
	
	int petid;
	String petstatus;
	String formdataname;
	String formadatastatus;
	
	//Add New Pet
	@Test
	public void testAddNewPet() {
		Pet newpetpayload = Payloads.PetPayload();
		
		petid = newpetpayload.getId();
		petstatus = newpetpayload.getStatus();
		
		given()
			.contentType(ContentType.JSON)
			.body(newpetpayload)
		.when()
			.post(Routes.ADD_NEW_PET)
		.then()
			.log().body()
			.statusCode(200)
			.body("id", notNullValue())
			.body("id", equalTo(petid))
			.body("category.id", equalTo(newpetpayload.getCategory().getId()))
			.body("photoUrls[0]", equalTo(newpetpayload.getPhotoUrls().get(0)));
		
	}
	
	//Get Pet By Id
	@Test
	public void testGetPetById() {
		
		given()
			.pathParam("id", petid)
		.when()
			.get(Routes.GET_PET_BY_ID)
		.then()
			.statusCode(200)
			.log().body()
			.contentType(ContentType.JSON)
			.body("size()", greaterThan(0))
			.body("id", notNullValue())
			.body("id", equalTo(petid));
	}

	
	//Get Pet By Status
	
	@Test
	public void testGetPetByStatus() {
		
		Response res = given()
				.pathParam("status",petstatus)
		.when()
			.get(Routes.GET_PET_BY_STATUS)
		.then()
			.statusCode(200)
			.extract().response();
		
		List<String> pstatus = res.jsonPath().getList("status",String.class);
		assertThat(isStatusCorrect(pstatus), is(true));
	}
	
	//Method to check if status is correct
	boolean isStatusCorrect(List<String> pstatus) {
		boolean statusfound = false;
		for(String p: pstatus) {
			statusfound = false;
			if(!(p.equalsIgnoreCase(petstatus))) {
				break;
			}
			else {
				statusfound = true;
			}
		}
		return statusfound;
	}
	
	//Update Pet with Form Data
	
	@Test
	public void testUpdatePetByFormData() {
		
		formdataname = configReader.getProperty("formdatapetname");
		formadatastatus = configReader.getProperty("formdatapetstatus");
		given()
			.pathParam("id", petid)
			.contentType("application/x-www-form-urlencoded")
			.formParam("name", formdataname)
			.formParam("status", formadatastatus)
		.when()
			.post(Routes.UPDATE_PET_BY_FORM_DATA)
		.then()
			.log().body()
			.statusCode(200);
	}
	
	//Upload Pet Image

	@Test
	public void testUploadfile() {

		File myfile = new File(".\\testdata\\dog.png");

		given()
			.pathParam("id", petid)
			.contentType("multipart/form-data")
			.multiPart("file",myfile)
		.when()
			.post(Routes.UPLOAD_IMAGE_BY_ID)
		.then()
			.log().body()
			.statusCode(200)
			.body("message", notNullValue())
		    .body("type", equalTo("unknown"));
	}
		
	//Delete Pet By Id
	@Test (dependsOnMethods= {"testAddNewPet"})
	public void testDeleteUser() {
		given()
			.pathParam("id", petid)
		.when()
			.delete(Routes.DELETE_PET_BY_ID)
		.then()
			.statusCode(200)
			.body("code", equalTo(200));

		//verify delete
		given()
			.pathParam("id", petid)
		.when()
			.get(Routes.GET_PET_BY_ID)
		.then()
			.statusCode(404);

	}
	
}
