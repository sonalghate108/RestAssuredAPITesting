package testcases;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.notNullValue;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import org.hamcrest.Matchers;
import org.testng.annotations.Test;
import io.restassured.http.ContentType;
import payloads.Payloads;
import pojo.Store1;
import routes.Routes;

public class StoreTestCases extends BaseClass{
	
	//Place New Order
	
	int orderid;
	int petid;
	@Test
	public void testCreateNewOrder() {
		
		Store1 newstorepayload = Payloads.StorePayload();
		petid = newstorepayload.getPetId();
		orderid = newstorepayload.getId();
		given()
			.contentType(ContentType.JSON)
			.body(newstorepayload)
		.when()
			.post(Routes.CREATE_ORDER)
		.then()
			.log().body()
			.statusCode(200)
			.time(Matchers.lessThan(2000L))
			.body("id", notNullValue())
			.body("petId", equalTo(petid))
			.body("id", equalTo(orderid))
			.assertThat().body(matchesJsonSchemaInClasspath("getorderschema.json"))	;
	}
	
	// Get Order By Id
	@Test(dependsOnMethods= {"testCreateNewOrder"})
	public void testGetOrderById() {
		System.out.println("Get Test case");
		given()
			.pathParam("id", orderid)
		.when()
			.get(Routes.GET_ORDER_BY_ID)

		.then()
			.statusCode(200)
			.log().body()
			.contentType(ContentType.JSON)
			.body("size()", greaterThan(0))
			.body("petId", equalTo(petid))
			.assertThat().body(matchesJsonSchemaInClasspath("getorderschema.json"));
	}

	//Delete Order By Id
	@Test(dependsOnMethods= {"testGetOrderById"})
	public void testDeleteOrderById() {
		given()
			.pathParam("id", orderid)
		.when()
			.get(Routes.DELETE_ORDER_BY_ID)
		.then()
			.statusCode(200)
			.log().body()
			.contentType(ContentType.JSON)
			.body("size()", greaterThan(0))
			.body("id", equalTo(orderid));
	}
	
	// Get Order By Incorrect Id
		@Test(dependsOnMethods= {"testCreateNewOrder"})
		public void testGetOrderByIncorrectId() {
			int incorrectorderid = configReader.getIntProperty("orderID");
			
			given()
				.pathParam("id", incorrectorderid)
			.when()
				.get(Routes.GET_ORDER_BY_ID)
			.then()
				.statusCode(404)
				.log().body()
				.contentType(ContentType.JSON)
				.body("size()", greaterThan(0))
				.body("message", equalTo("Order not found"));
		}
		

		// Get Inventory
		@Test(dependsOnMethods= {"testCreateNewOrder"})
		public void testGetInventory() {
			System.out.println("Get Inventory Test case");
			given()
			.when()
				.get(Routes.GET_INVENTORY)
			.then()
				.statusCode(200)
				.log().body()
				.contentType(ContentType.JSON)
				.body("size()", greaterThan(0))
				.assertThat().body(matchesJsonSchemaInClasspath("inventoryschema.json"));
		}

}
