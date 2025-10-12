package testcases;

import org.testng.annotations.Test;

import routes.Routes;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matcher.*;
import static org.hamcrest.MatcherAssert.assertThat;
import pojo.Product;
import routes.Routes;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import payloads.Payloads;

import org.testng.ITestContext;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
import static org.hamcrest.MatcherAssert.assertThat;
import java.util.List;

public class ProductTest extends BaseClass{

	@Test
	public void testGetAllProducts() {
		given()
		.when()
			.get(Routes.GET_ALL_PRODUCTS)
		.then()
			.statusCode(200).body("size()", greaterThan(0));
		//.log().body();
		//extract()		.response().body();
	}
	
	//get product by id
	@Test
	public void testProductById() {
		int productId = configReader.getIntProperty("productId");
		given()
			.pathParam("id", productId)
		.when()
			.get(Routes.GET_A_PRODUCT)
		.then()
			.statusCode(200)
			.log().body();
		
	}
	
	//Add new Product
	
	@Test
	public void testAddNewProduct() {
		
		Product newProduct = Payloads.ProductPayload();
	int proid = given()
			.contentType(ContentType.JSON)
			.body(newProduct)
		.when()
			.post(Routes.Add_NEW_PRODUCT)
		
		.then()
			.log().body()
			.statusCode(201)
			.body("id", notNullValue())
			.body("title", equalTo(newProduct.getTitle()))
			.extract().jsonPath().getInt("id");
	
	System.out.println(proid);
	}
	
	//update product
	
	@Test
	public void testUpdateProduct() {
		
		int productId = configReader.getIntProperty("productId");
		Product updatedProduct = Payloads.ProductPayload();
		
		given()
			.contentType(ContentType.JSON)
			.body(updatedProduct)
			.pathParams("id",productId)
		.when()
			.put(Routes.UPDATE_PRODUCT)
		.then()
			.log().all()
			.statusCode(200)
			.body("title", equalTo(updatedProduct.getTitle()));
			
	}
	
	//delete product
	
	@Test
	public void testDeleteProduct() {
		int productId = configReader.getIntProperty("productId");
		
		given()
			.pathParam("id", productId)
		.when()
			.delete(Routes.DELETE_PRODUCTS)
		.then()
			.statusCode(200);
	}
}
